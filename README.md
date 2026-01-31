# PDF Reader Android App

A simple and lightweight PDF reader application for Android devices built with Kotlin and Android PDF Viewer library.

## Features

- **PDF File Selection**: Choose PDF files from device storage using the built-in file picker
- **Zoom Controls**: Zoom in/out functionality with smooth animations
- **Fit Options**: Fit to width or fit to page viewing modes
- **Page Navigation**: Navigate through PDF pages with scroll handle
- **Page Counter**: Display current page and total pages
- **Permission Handling**: Automatic storage permission requests
- **Modern UI**: Clean Material Design interface

## Screenshots

The app provides a clean interface with:
- Top panel with file selection button and page information
- Main PDF viewing area
- Bottom control panel with zoom and fit options

## Requirements

- Android 7.0 (API level 24) or higher
- Storage permission for reading PDF files

## Installation

### Prerequisites

- Android Studio Arctic Fox or later
- Android SDK with API level 24+
- Java 8 or higher

### Setup Instructions

1. **Clone or download this project**
   ```bash
   git clone <repository-url>
   cd pdf-reader
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project folder and select it

3. **Sync Project**
   - Android Studio will automatically sync the project
   - Wait for Gradle sync to complete

4. **Build and Run**
   - Connect an Android device or start an emulator
   - Click the "Run" button or press `Shift + F10`

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/pdfreader/
│   │   └── MainActivity.kt          # Main activity with PDF viewing logic
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml    # Main UI layout
│   │   ├── values/
│   │   │   ├── strings.xml          # String resources
│   │   │   ├── colors.xml           # Color definitions
│   │   │   └── themes.xml           # App themes
│   │   └── xml/
│   │       ├── backup_rules.xml     # Backup configuration
│   │       └── data_extraction_rules.xml
│   └── AndroidManifest.xml          # App manifest with permissions
├── build.gradle                     # App-level build configuration
└── proguard-rules.pro              # ProGuard rules
```

## Dependencies

- **Android PDF Viewer**: `com.github.barteksc:android-pdf-viewer:3.2.0-beta.1`
- **AndroidX Libraries**: Core, AppCompat, Material Design, ConstraintLayout
- **Activity Result API**: For file picker functionality

## Usage

1. **Launch the app** on your Android device
2. **Grant storage permission** when prompted
3. **Tap "Select PDF"** to choose a PDF file from your device
4. **Use the controls** at the bottom to:
   - Zoom in/out
   - Fit to width
   - Fit to page
5. **Navigate pages** by scrolling or using the scroll handle

## Key Features Explained

### PDF Rendering
The app uses the `android-pdf-viewer` library which provides:
- High-quality PDF rendering
- Smooth scrolling and zooming
- Memory-efficient page loading
- Support for various PDF features

### File Handling
- Uses Android's Activity Result API for file selection
- Creates temporary files for PDF processing
- Automatic cleanup of temporary files
- Proper permission handling for storage access

### UI/UX Design
- Material Design 3 components
- Responsive layout that works on different screen sizes
- Intuitive control placement
- Clear visual feedback for user actions

## Customization

### Adding New Features
You can extend the app by:
- Adding bookmark functionality
- Implementing text search
- Adding annotation support
- Creating a file history

### Modifying UI
- Edit `activity_main.xml` for layout changes
- Update `colors.xml` and `themes.xml` for styling
- Modify `strings.xml` for text changes

## Troubleshooting

### Common Issues

1. **Permission Denied**
   - Ensure storage permission is granted
   - Check Android version compatibility

2. **PDF Not Loading**
   - Verify PDF file is not corrupted
   - Check file size (very large files may cause issues)

3. **Build Errors**
   - Clean and rebuild project
   - Check Android Studio and SDK versions
   - Verify all dependencies are properly synced

## Contributing

Feel free to contribute to this project by:
- Reporting bugs
- Suggesting new features
- Submitting pull requests
- Improving documentation

## License

This project is open source and available under the MIT License.

## Acknowledgments

- [Android PDF Viewer](https://github.com/barteksc/AndroidPdfViewer) library
- Android team for excellent development tools
- Material Design team for UI guidelines
