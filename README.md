# SmartHome Android

Android WebView wrapper for the existing ESP32-S3 SmartHome dashboard.

## Use
1. Connect the phone to the ESP32 access point `SmartHome-ESP32`.
2. Open the app. It loads `http://192.168.4.1/`.
3. The web dashboard remains hosted by the ESP32 and is not modified by this app.

## Build
GitHub Actions builds a debug APK on every push to `main`, or manually from the Actions tab.
