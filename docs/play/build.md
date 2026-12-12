# Building the bundle

## Toolchain

- JDK 17
- Gradle 8.11.1
- Android SDK: platform android-36, build-tools 36.0.0
- Android Gradle Plugin 8.9.3 (the first line that supports compileSdk 36)

## Build

```
export JAVA_HOME=<jdk17>
export ANDROID_HOME=<android-sdk>
gradle :app:bundleRelease      # app/build/outputs/bundle/release/app-release.aab
gradle :app:assembleRelease    # app/build/outputs/apk/release/app-release.apk
```

Version 2.2 is `versionCode 5`, `versionName '2.2'`, `minSdk 24`, `targetSdk 36`,
`compileSdk 36`, application id `app.kayan.store`.

## Signing

Both files are signed with the upload keystore configured in `keystore.properties` at the
repo root (gitignored; the keystore file itself lives outside the repository):

- certificate: `CN=Karim Alaraby, OU=KAYAN, O=KAYAN, L=Beni Suef, ST=Beni Suef, C=EG`, valid to 2054
- certificate SHA-256: `fb5e93bfcd5a9c5292c895eb2fa734588b1eda117b836ffe53b053dd79df5447`

Google Play App Signing is mandatory for new apps uploaded as a bundle, so this key becomes
the **upload key**: Google keeps the app signing key and re-signs the bundle for devices.
That does not make the keystore disposable. Google identifies the uploader by it, and an
update signed with a different key is rejected. Keep the upload keystore and its password
somewhere outside this repository.

## Files for 2.2

| File | Bytes | SHA-256 |
| --- | --- | --- |
| `KAYAN-2.2.apk` | 2,831,955 | `aae42bf46ef175fa9b756ffd40a05be0d4bbd6c2f257f63ec281d858dc3ed8e8` |
| `KAYAN-2.2.aab` | 2,838,020 | `dab38ed049f5e4c2c04179d554f2a2a0c91722e77728c124b2d44500dd2c11cd` |

Both are attached to the GitHub release `v2.2`.

## Checks run on this build

- `apksigner verify --print-certs` on the APK: signer `CN=Karim Alaraby, O=KAYAN, L=Beni Suef, C=EG`.
- `jarsigner -verify` on the AAB: `jar verified`, same certificate.
- `aapt2 dump badging`: `versionCode='5' versionName='2.2' targetSdkVersion:'36'`,
  label `KAYAN`.
- `gradle :app:testDebugUnitTest`: `ShotsTest` (14 screens at 1080x2340) and `PlayShotsTest`
  (12 listing screens at 1080x1920 plus the deletion evidence) both pass.

## Every later version

Raise `versionCode` by one, keep `versionName` in step with the release, keep the same
keystore, and rebuild both files. Play refuses a bundle whose `versionCode` it has already
seen.
