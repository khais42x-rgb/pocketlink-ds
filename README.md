# PocketLink DS

**PocketLink DS** is an enhanced Android Nintendo DS emulator based on melonDS, optimized for local Wi-Fi room multiplayer, C-Gear Infrared (IR) interactions, custom dual-screen layouts, and seamless RetroAchievements integration.

---

## Key Features

- **Multiplayer & C-Gear IR Bridge:**
  - Local DS multiplayer over Wi-Fi Direct and room networks (Download Play, PictoChat, and wireless room battles).
  - Virtual NTR-031 IR bridge for Pokémon HeartGold, SoulSilver, Black, White, Black 2, and White 2 (C-Gear IR trades, battles, and Pokewalker/IR interactions).

- **Performance & Video Rendering:**
  - Fast OpenGL ES 3.2 and Vulkan rendering backends with upscaled internal resolution options.
  - RetroArch librashader support for custom post-processing shaders and CRT/LCD filters.

- **Custom Dual-Screen Layouts:**
  - Flexible layout presets: Default Asymmetric, Swapped Asymmetric, and Equal 50/50 Dual Screen.
  - Interactive Layout Editor with linked/grouped controls for custom touch control placement.

- **RetroAchievements:**
  - Full RetroAchievements support with online and offline achievement tracking, softcore/hardcore modes, and leaderboards.

- **Audio & Input:**
  - Instant Oboe low-latency audio engine with one-tap native muting.
  - Customizable virtual gamepad with responsive haptic feedback and physical controller support.

---

## Building from Source

### Requirements
- Android SDK (API 36 / Android 16 build tools)
- Android NDK 28 (`28.0.13004108`)
- JDK 17+

### Build Commands

To build the GitHub Production Release APK:

```bash
./gradlew :app:assembleGitHubProdRelease
```

The compiled APK will be located at:
`app/build/outputs/apk/gitHubProd/release/app-gitHub-prod-release.apk`

---

## App Package & Storage Locations

- **Application ID:** `me.magnum.melondualds`
- **Default Saves Location:** `Android/data/me.magnum.melondualds/files/saves`
- **Default States Location:** `Android/data/me.magnum.melondualds/files/states`

---

## Credits & Upstream Acknowledgments

PocketLink DS builds upon the incredible work of the open-source Nintendo DS emulation community:

- **melonDS core:** [Arstaitt and the melonDS team](https://melonds.kuribo64.net/)
- **melonDS Android frontend foundation:** [rafaelvcaetano](https://github.com/rafaelvcaetano/melonDS-android)
- **Multiplayer & WatermelonDS groundwork:** [SapphireRhodonite](https://github.com/SapphireRhodonite/WatermelonDS)
