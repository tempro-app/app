# tempro app

Client apps of [tempro](https://github.com/tempro-app), an open-source
(AGPL-3.0) booking platform for hair salons and barbershops, built with
Kotlin Multiplatform and Compose Multiplatform.

> **Status: early development.**
>
> **The build has not been verified locally yet.** The build files were written
> without Gradle or the Android SDK available; CI is the first place where they
> run. Expect small fixes on the first CI run.

## Modules

| Module | Targets | Contents |
|---|---|---|
| `shared` | Android, desktop (JVM), web (Wasm) | Models, API client, use cases. Logic is unit tested in `commonTest`. |
| `composeApp` | Android (Play Store), desktop (Windows, Linux), web (Wasm demo) | Compose Multiplatform UI for customers, barbers and owners. |
| `tvApp` | Android TV | In-salon TV screen paired with a code; shows current and next appointments. |

## Versions

Pinned in [`gradle/libs.versions.toml`](gradle/libs.versions.toml): Gradle 8.14.3,
Kotlin 2.2.20, Compose Multiplatform 1.9.0, Android Gradle Plugin 8.13.0,
JDK 21 toolchain. Newer major versions exist (Kotlin 2.5, AGP 9, Gradle 9);
upgrading to AGP 9 requires moving the Android application into its own
module, which is planned as a separate change.

## Gradle wrapper

`gradlew`, `gradlew.bat` and `gradle/wrapper/gradle-wrapper.properties` are
included, but `gradle/wrapper/gradle-wrapper.jar` is not yet. CI generates it
with `gradle/actions/setup-gradle`. To create it locally (requires a Gradle
installation) and then commit it:

```sh
gradle wrapper --gradle-version 8.14.3 --distribution-type bin
```

## Running tests

Requirements: JDK 21 and the Android SDK (`ANDROID_HOME` or `local.properties`).

```sh
./gradlew :shared:desktopTest :composeApp:desktopTest :tvApp:testDebugUnitTest
./gradlew :composeApp:assembleDebug :tvApp:assembleDebug
./gradlew :composeApp:run                              # desktop app
./gradlew :composeApp:wasmJsBrowserDevelopmentRun      # web demo
```

## Before publishing

- The Android `applicationId` (`io.github.temproapp`) is a placeholder and is
  permanent once uploaded to Google Play: decide it first.
- Release signing keys must never be committed; CI will read them from secrets.

## License

[GNU Affero General Public License v3.0](LICENSE).
