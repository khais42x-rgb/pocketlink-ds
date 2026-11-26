# PocketLink DS — MVP status

**Working title only.** This is an original Android DS-emulator project based on the open-source WatermelonDS Android codebase; it does not use DraStic's proprietary code or branding. The workspace is based on upstream commit `d1c239a` from the `Develop` branch.

## Required local trading behavior

The target is to run **two compatible Pokémon DS games**, each with its own ROM and independent save, and connect their local wireless sessions on one device. Examples include Pokémon Platinum with SoulSilver (Generation IV), and Pokémon Black with Black 2 (Generation V). Each title must use its own game ROM and save. The app must not require both sides to launch the same ROM.

Compatibility is determined by the games' own link rules, not by allowing every arbitrary pair. Generation IV titles can trade with compatible Generation IV titles; Generation V titles can trade with compatible Generation V titles. Generation IV to Generation V is a separate, one-way Poké Transfer flow, not a normal two-way trade.

After play, the user must be able to save each emulated player's result back to its corresponding save, or discard without changing either original.

## Current prototype status

The updated source now adds a picker for the second compatible DS game ROM and a separate picker for its save, then passes a distinct ROM to each emulated player. It stages the two save files independently and supports saving both results or discarding them. This cross-title path has **not yet been compiled or tested on a device**; the APK built earlier on the user's PC is the older same-ROM prototype and must be rebuilt before testing it.

The save writeback flow includes pre-session snapshots, conflict checks, verification, and recovery markers. The existing temporary-clone action remains available. Programmatic game/version/region compatibility validation is not implemented, so the user must select titles that the games themselves allow to trade between, and select the correct save for the second title.

## Build on Windows

Open this folder in Android Studio. The project needs **JDK 21**, Android SDK Platform 36, NDK `28.0.13004108`, CMake, Git, and Rust (`cargo`/`rustup`). After applying the cross-title update, rebuild with:

```powershell
.\gradlew.bat :app:buildLibrashaderAndroid
.\gradlew.bat :app:assembleGitHubProdDebug
```

The debug APK is expected at:

```text
app\build\outputs\apk\gitHubProd\debug\app-gitHub-prod-debug.apk
```

The earlier debug APK built successfully on the user's Windows PC, but it contains the older same-ROM prototype. Installation, emulator startup, in-game trading, and writeback have not yet been confirmed on a device. The updated cross-title path has not yet been compiled. For a fair performance test, build `:app:assembleGitHubProdRelease`; local builds without a keystore fall back to Android's debug signing key only for testing and must not be distributed.

## Licensing and content

The base project is GPL-3.0. Preserve its notices and comply with the license when distributing a modified build. Do not bundle Nintendo ROMs, BIOS, or firmware; users must provide their own legally obtained files.
