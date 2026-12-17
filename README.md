# PV Cloud Phones — Android Project v1.0

A lightweight native Android **local profile manager** with a dark premium UI.

## Included
- Create, edit, and delete 10+ local test profiles
- Store profile labels for model, Android version, storage and GPS test location
- Local persistence using SharedPreferences
- No login, analytics, ads, or network permissions

## Important limitations
This is **not a cloud Android emulator**. It does not boot Android virtual machines, allocate separate public IP addresses, spoof hardware identifiers, change IMEI, or provide real GPS simulation. The model, Android version, storage and GPS fields are profile metadata for organizing authorized tests. A separate cloud runtime/server and secure API integration would be required for actual remote devices.

## Build
Open this folder in Android Studio (or a compatible Android Gradle IDE), allow Gradle sync, then Build > Build APK(s).
- Gradle plugin: 8.7.3
- Compile SDK: 35
- Minimum Android: 6.0 (API 23)
- Target SDK: 28

If your mobile IDE cannot download Android Gradle Plugin 8.7.3 or SDK 35, use a compatible installed SDK/plugin version.

## Build APK on GitHub (phone-only workflow)

1. Create a GitHub repository named `PV-Cloud-Phones`.
2. Extract this ZIP on your phone and upload the **contents** of the project (including the hidden `.github` folder) to the repository root.
3. Commit the files to the `main` branch.
4. Open the repository's **Actions** tab. Select **Build PV Cloud Phones APK** and tap **Run workflow** if it has not started automatically.
5. Wait for the green successful run. Open that run, find **Artifacts**, and download `PV-Cloud-Phones-debug-apk`.
6. Extract the downloaded artifact ZIP and install `app-debug.apk`. Android may ask you to allow installation from that browser/file manager.

The workflow builds a **debug APK**. It is suitable for personal testing, not a production release. For a production release, configure a securely stored signing key and GitHub Actions secrets.

### Important
- Upload the project files and folders, not the outer ZIP as a single file.
- Ensure `.github/workflows/android.yml` is present in the repository. Some mobile file managers hide dot-folders.
- This APK is a local profile manager only; it does not itself provide cloud Android devices, separate public IPs, or hardware identity changes.
