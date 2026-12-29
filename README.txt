NEXLOCK - Android App Lock starter project

BUILD APK VIA GITHUB ACTIONS (from phone):
1. Extract this ZIP.
2. Create a new GitHub repository named NEXLOCK (Public or Private).
3. Upload all extracted FILES and FOLDERS to the repository root. Make sure .github/workflows/build.yml is included.
4. Commit the files to the main branch.
5. Open the repository > Actions > "Build NEXLOCK APK" > Run workflow.
   A push to main also starts the build automatically.
6. Wait until the workflow is green, open the completed workflow run, scroll to Artifacts, and download NEXLOCK-debug-apk.
7. Extract the downloaded artifact ZIP; inside is app-debug.apk.

Project notes:
- This is a source project, not a ready-to-install APK.
- GitHub Actions uses JDK 17, Android SDK, and Gradle 8.9.
- The initial version supports a PIN and a sample list of apps. The app list uses common package IDs and may need adjustment for apps installed on your phone.
- After installing, create a PIN, select apps, then enable NEXLOCK under Android Settings > Accessibility.
- Android requires the user to manually grant Accessibility access. Only enable accessibility services from software you trust.
- Fingerprint unlock, PIN recovery, stronger tamper resistance, and broad device compatibility are not implemented yet.
- This is an early prototype; test carefully before relying on it to protect important data.
