# Android builds in Codex Cloud

Connect GitHub, select `LowGradeTechie/mantra` and use `main` for the first setup. In the [Cloud environment settings](https://developers.openai.com/codex/cloud/environments/), choose a manual setup script. Run it from the repository root.

```bash
bash scripts/cloud.sh setup
```

Before the first SDK installation, review the [Android SDK terms](https://developer.android.com/studio#downloads). If accepted, set the environment variable `MANTRA_ACCEPT_ANDROID_LICENSE` to `yes` for setup. An existing accepted SDK license in `~/.cache/mantra/sdk/licenses` also works. No GitHub tokens, release keys or Windows paths belong in setup.

Use Linux x86_64 with Bash, curl, unzip, sha256sum and JDK 17. Set `JAVA_HOME` if needed. On Debian or Ubuntu, setup can install OpenJDK 17 as root. Allow setup network access to Google Android SDK and Maven repositories, Gradle distributions and their redirects, Maven Central and Unicode.org. Leave task network access off for the normal checks.

Setup installs Android platform 36, build tools 35.0.0 and platform tools under `~/.cache/mantra/sdk`. It checks the command-line tools archive and Unicode 7 archive against SHA-256 pins and verifies the normalization corpus against the Phase 03 brief. Gradle uses the committed wrapper, locks and dependency verification metadata. Keep the home directory and Gradle cache between setup and tasks. The script restores the environment on each invocation.

## First task

Run these commands from the root. The first runs the complete host check. The second illustrates how to rerun one test suite.

```bash
bash scripts/cloud.sh check
bash scripts/cloud.sh gradle :domain:test --rerun-tasks
```

The host check validates the module graph, runs domain and Android debug unit tests, builds debug and instrumentation APKs and runs app debug lint. Look under `platforms/android/app/build/outputs/apk/` for APKs and each module's `build/test-results/` for JUnit XML. An instrumentation APK build does not execute its tests.

After changes to the wrapper, SDK, dependency graph or setup script, rerun setup with network access and refresh the Cloud cache. Extra Gradle tasks may need additional artifacts. Investigate missing dependencies or checksum failures before changing locks or verification metadata. Never disable verification to make a build pass.

## Linux verification on 2026-12-30

Ubuntu under WSL, x86_64, Corretto 17 and Gradle 8.13 passed the host checks with the SDK packages and downloaded archives already staged. The online build produced both debug APKs. JUnit XML recorded 16 domain tests and one app test with zero skips, failures or errors. Debug lint reported zero errors and two warnings for the wrapper version and missing application icon. The initial offline invocation included a trailing carriage return in the lint task name. After normalizing the script, `bash scripts/cloud.sh check` passed offline with 15 tasks executed and 191 up to date. A fresh managed Cloud setup and emulator tests remain unverified.

## Continuing Phase 03

Read [state](STATE.md) and [progress](PROGRESS.md) before resuming. The Windows scripts under `platforms/android/verification/` still own the signed emulator runs, fault injection and timing measurements. Their lab images and prior evidence live outside Git. Keep P03-C open until the controlled M36T repeat and remaining acceptance checks have evidence. Use the same source revision on both hosts. Do not start Phase 04 from a passing Cloud build.
