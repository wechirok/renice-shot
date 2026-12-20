<p align="center">
  <img src="src/main/resources/assets/renice-shot/icon.png" width="160" alt="Renice Shot" />
</p>

<p align="center">
  Take screenshots at a higher resolution than your game window.<br />
  By default, <code>F9</code> saves a 4K PNG in Minecraft’s <code>screenshots</code> folder.
</p>

<p align="center">
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/requires/fabric-api_vector.svg" height="44" alt="Requires Fabric API" /></a>
  <a href="https://fabricmc.net/"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/supported/fabric_vector.svg" height="44" alt="Available for Fabric" /></a>
  <a href="https://modrinth.com/mod/renice-shot"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/available/modrinth_vector.svg" height="44" alt="Available on Modrinth" /></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/renice-shot"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/available/curseforge_vector.svg" height="44" alt="Available on CurseForge" /></a>
  <a href="https://github.com/wechirok/renice-shot/issues"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/documentation/issues_vector.svg" height="44" alt="Report an issue" /></a>
</p>

## Features

* Set the width and height or choose a preset from 1× to 4×. At 1920 × 1080, the 2× preset gives you a 3840 × 2160 screenshot.
* Use the same settings for `F2`.
* Give shaders a few extra frames to adjust before capture.
* Save as PNG, JPG, TGA or BMP.
* Add the world or server name and timestamp to filenames with `%world%` and `%time%`.

## Improvements

This fork of [Fabrishot](https://github.com/ramidzkh/fabrishot) keeps pace with Minecraft updates.

* Steady view. The last frame stays on screen while the screenshot renders. `Hide HUD` removes the interface only from the saved image.
* Separate controls. With `Override mods` enabled, compatible mods can take 4K screenshots while `F2` uses your usual resolution.
* Capture queue. Press `F9` several times and the mod takes each shot in order.
* Unique filenames. Each shot reserves its own filename, even within the same second.
* Error recovery. If capture fails, the mod restores your HUD and resolution, removes partial files and reports the error in chat and in the log.

## Settings

Install [Fabric API](https://modrinth.com/mod/fabric-api) on the client. Configure the mod in `config/renice-shot.properties` or in game with [Mod Menu](https://modrinth.com/mod/modmenu) and [Cloth Config](https://modrinth.com/mod/cloth-config).

<details>
<summary>Building from source</summary>

Clone this repository and use JDK 25 as specified in [build.gradle](build.gradle). Run the Gradle wrapper from the project root.

Linux and macOS

```sh
sh ./gradlew build
```

Windows (PowerShell)

```powershell
.\gradlew.bat build
```

The compiled `.jar` is in `build/libs/`.

</details>

## License

Copyright (c) 2021 Ramid Khan<br />
Copyright (c) 2026 Wechirok

Released under the [MIT License](LICENSE).

<p align="center">
  <a href="https://ko-fi.com/wechirok"><img src="https://cdn.jsdelivr.net/gh/intergrav/devins-badges@0a3449fd26bf1375d2c5c26f096c8f30aa358766/assets/cozy/donate/kofi-singular_vector.svg" height="44" alt="Support me on Ko-fi" /></a>
</p>
