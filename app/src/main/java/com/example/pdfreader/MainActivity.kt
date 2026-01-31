package com.example.pdfreader

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.github.barteksc.pdfviewer.PDFView
import com.github.barteksc.pdfviewer.listener.OnPageChangeListener
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
import com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle
import java.io.File

class MainActivity : AppCompatActivity(), OnPageChangeListener, OnLoadCompleteListener {

    private lateinit var pdfView: PDFView
    private lateinit var btnSelectPdf: android.widget.Button
    private lateinit var btnZoomIn: android.widget.Button
    private lateinit var btnZoomOut: android.widget.Button
    private lateinit var btnFitWidth: android.widget.Button
    private lateinit var btnFitPage: android.widget.Button
    private lateinit var tvPageInfo: android.widget.TextView

    private var currentPage = 0
    private var totalPages = 0
    private var pdfFile: File? = null

    private val filePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { loadPdfFromUri(it) }
    }

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            openFilePicker()
        } else {
            Toast.makeText(this, getString(R.string.permission_required), Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        pdfView = findViewById(R.id.pdfView)
        btnSelectPdf = findViewById(R.id.btnSelectPdf)
        btnZoomIn = findViewById(R.id.btnZoomIn)
        btnZoomOut = findViewById(R.id.btnZoomOut)
        btnFitWidth = findViewById(R.id.btnFitWidth)
        btnFitPage = findViewById(R.id.btnFitPage)
        tvPageInfo = findViewById(R.id.tvPageInfo)
    }

    private fun setupClickListeners() {
        btnSelectPdf.setOnClickListener {
            checkPermissionAndOpenFilePicker()
        }

        btnZoomIn.setOnClickListener {
            pdfView.zoomWithAnimation(pdfView.zoom + 0.1f)
        }

        btnZoomOut.setOnClickListener {
            pdfView.zoomWithAnimation(pdfView.zoom - 0.1f)
        }

        btnFitWidth.setOnClickListener {
            pdfView.fitToWidth()
        }

        btnFitPage.setOnClickListener {
            pdfView.fitToPage()
        }
    }

    private fun checkPermissionAndOpenFilePicker() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED -> {
                openFilePicker()
            }
            ActivityCompat.shouldShowRequestPermissionRationale(
                this,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) -> {
                Toast.makeText(this, getString(R.string.permission_required), Toast.LENGTH_LONG).show()
                permissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
            }
            else -> {
                permissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
            }
        }
    }

    private fun openFilePicker() {
        filePickerLauncher.launch("application/pdf")
    }

    private fun loadPdfFromUri(uri: Uri) {
        try {
            contentResolver.openInputStream(uri)?.use { inputStream ->
                val tempFile = File.createTempFile("temp_pdf", ".pdf", cacheDir)
                tempFile.outputStream().use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
                pdfFile = tempFile
                displayPdf(tempFile)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading PDF: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun displayPdf(file: File) {
        pdfView.fromFile(file)
            .defaultPage(0)
            .onPageChange(this)
            .onLoad(this)
            .enableAnnotationRendering(true)
            .scrollHandle(DefaultScrollHandle(this))
            .spacing(10)
            .load()
    }

    override fun onPageChanged(page: Int, pageCount: Int) {
        currentPage = page + 1
        totalPages = pageCount
        updatePageInfo()
    }

    override fun loadComplete(nbPages: Int) {
        totalPages = nbPages
        updatePageInfo()
    }

    private fun updatePageInfo() {
        tvPageInfo.text = getString(R.string.page_info, currentPage, totalPages)
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up temporary file
        pdfFile?.let { file ->
            if (file.exists()) {
                file.delete()
            }
        }
    }
}
