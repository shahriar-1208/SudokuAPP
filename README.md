# Sudoku for Android (Kotlin)

A Kotlin app that runs your Sudoku game full-screen in a WebView, fully offline.
The game itself lives in app/src/main/assets/index.html.

## Build the APK
1. Install Android Studio (free): https://developer.android.com/studio
2. File > Open... and choose this SudokuApp folder. Wait for "Gradle sync" to finish.
3. Menu: Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Click "locate" in the popup. The file is app/build/outputs/apk/debug/app-debug.apk
5. Copy it to your phone and tap it to install (allow "install unknown apps" when asked).

Or run a phone/emulator straight from Android Studio with the green Run button.

## Updating the game later
Replace app/src/main/assets/index.html with a new version and rebuild.

## Publishing to Google Play
Use Build > Generate Signed Bundle / APK to create a release build signed with your own key.

## No Android Studio? Let GitHub build the APK for free
1. Create a free GitHub account and a new repository.
2. Upload everything in this folder (keep the .github folder).
3. Open the repository's "Actions" tab. The "Build APK" job runs automatically (about 3-5 minutes).
4. Open the finished run and download "Sudoku-APK" from Artifacts. Unzip it to get app-debug.apk.
