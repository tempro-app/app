# tempro app

Client apps of [tempro](https://github.com/tempro-app), an open-source
(AGPL-3.0) booking platform for hair salons and barbershops, built with
Kotlin Multiplatform and Compose Multiplatform.

> **Status: early development.** Only a scaffold exists so far.

## Modules

| Module | Targets | Contents |
|---|---|---|
| `shared` | Android, desktop (JVM), web (Wasm) | Platform-independent logic, unit tested in `commonTest`. Today: `SemanticVersion`. Planned: models, API client, use cases. |
| `composeApp` | Android (library), desktop (Windows, Linux), web (Wasm demo) | Compose Multiplatform UI for customers, barbers and owners. |
| `androidApp` | Android (Play Store) | Android application shell (`MainActivity`, manifest, `applicationId`) around `composeApp`. |
| `tvApp` | Android TV | In-salon TV screen paired with a code; shows current and next appointments. |

## Versions

- **Gradle** is pinned in
  [`gradle/wrapper/gradle-wrapper.properties`](gradle/wrapper/gradle-wrapper.properties),
  together with the SHA-256 of the distribution.
- **Libraries, plugins, SDK levels and JVM targets** (Kotlin, Compose
  Multiplatform, Android Gradle Plugin, JDK toolchain) are pinned in
  [`gradle/libs.versions.toml`](gradle/libs.versions.toml).

## Gradle wrapper

The official wrapper (`gradlew`, `gradlew.bat`, `gradle/wrapper/`) is
committed; always build with `./gradlew`. CI validates
`gradle-wrapper.jar` against the official Gradle checksums. To upgrade Gradle:

```sh
./gradlew wrapper --gradle-version <version> --gradle-distribution-sha256-sum <sha256>
```

Take the checksum from <https://gradle.org/release-checksums/>.

## Running tests

Requirements: JDK 21 and the Android SDK (`ANDROID_HOME` or `local.properties`).

```sh
./gradlew :shared:desktopTest :composeApp:desktopTest :tvApp:testDebugUnitTest
./gradlew :androidApp:assembleDebug :tvApp:assembleDebug
./gradlew :composeApp:run                              # desktop app
./gradlew :composeApp:wasmJsBrowserDevelopmentRun      # web demo
```

## Before publishing

- The Android `applicationId` (`io.github.temproapp`) is a placeholder and is
  permanent once uploaded to Google Play: decide it first.
- Release signing keys must never be committed; CI will read them from secrets.

## License

[GNU Affero General Public License v3.0](LICENSE).
