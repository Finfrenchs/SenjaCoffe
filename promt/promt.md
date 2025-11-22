Ketika run error seperti berikut. pejari dan perbaiki. lalau jelaskan pada saya.

6 issues were found when checking AAR metadata:

1.  Dependency 'androidx.activity:activity-ktx:1.11.0' requires libraries and applications that
    depend on it to compile against version 36 or later of the
    Android APIs.

    :app is currently compiled against android-35.

    Also, the maximum recommended compile SDK version for Android Gradle
    plugin 8.6.0 is 35.

    Recommended action: Update this project's version of the Android Gradle
    plugin to one that supports 36, then update this project to use
    compileSdk of at least 36.

    Note that updating a library or application's compileSdk (which
    allows newer APIs to be used) can be done separately from updating
    targetSdk (which opts the app in to new runtime behavior) and
    minSdk (which determines which devices the app can be installed
    on).

2.  Dependency 'androidx.activity:activity-ktx:1.11.0' requires Android Gradle plugin 8.9.1 or higher.

    This build currently uses Android Gradle plugin 8.6.0.

3.  Dependency 'androidx.activity:activity-compose:1.11.0' requires libraries and applications that
    depend on it to compile against version 36 or later of the
    Android APIs.

    :app is currently compiled against android-35.

    Also, the maximum recommended compile SDK version for Android Gradle
    plugin 8.6.0 is 35.

    Recommended action: Update this project's version of the Android Gradle
    plugin to one that supports 36, then update this project to use
    compileSdk of at least 36.

    Note that updating a library or application's compileSdk (which
    allows newer APIs to be used) can be done separately from updating
    targetSdk (which opts the app in to new runtime behavior) and
    minSdk (which determines which devices the app can be installed
    on).

4.  Dependency 'androidx.activity:activity-compose:1.11.0' requires Android Gradle plugin 8.9.1 or higher.

    This build currently uses Android Gradle plugin 8.6.0.

5.  Dependency 'androidx.activity:activity:1.11.0' requires libraries and applications that
    depend on it to compile against version 36 or later of the
    Android APIs.

    :app is currently compiled against android-35.

    Also, the maximum recommended compile SDK version for Android Gradle
    plugin 8.6.0 is 35.

    Recommended action: Update this project's version of the Android Gradle
    plugin to one that supports 36, then update this project to use
    compileSdk of at least 36.

    Note that updating a library or application's compileSdk (which
    allows newer APIs to be used) can be done separately from updating
    targetSdk (which opts the app in to new runtime behavior) and
    minSdk (which determines which devices the app can be installed
    on).

6.  Dependency 'androidx.activity:activity:1.11.0' requires Android Gradle plugin 8.9.1 or higher.

    This build currently uses Android Gradle plugin 8.6.0.

Solusi
Penjelasan Error

Masalah:
- androidx.activity:activity:1.11.0 membutuhkan:
    - Android Gradle Plugin (AGP) 8.9.1 atau lebih tinggi
    - compileSdk 36 atau lebih tinggi
- Project kamu menggunakan:
    - AGP 8.6.0
    - compileSdk 35

Solusi yang saya terapkan:
Menurunkan versi activity dari 1.11.0 → 1.9.2 di libs.versions.toml agar
kompatibel dengan AGP 8.6.0 dan compileSdk 35.

Alternatif lain (jika ingin pakai activity 1.11.0):
1. Update AGP ke 8.9.1+ di libs.versions.toml
2. Update compileSdk dan targetSdk ke 36 di app/build.gradle.kts

Tapi ini memerlukan update Android Studio dan mungkin dependency lain, jadi
solusi downgrade lebih aman.
