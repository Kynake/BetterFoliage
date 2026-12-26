<img alt="banner" src="https://github.com/user-attachments/assets/ab68b2ae-8350-4fb3-9773-a38ae8e7584c" />

<sup>**[CurseForge](https://www.curseforge.com/minecraft/mc-mods/better-foliage-legacy-edition) | [Modrinth](https://modrinth.com/mod/better-foliage-legacy-edition)**</sup>

# Better Foliage - Legacy Edition

A modern fork of [BetterFoliage](https://www.curseforge.com/minecraft/mc-mods/better-foliage) by octarine_noise for Minecraft 1.7.10 with improved performance and mod support.
This mod alters the appearance of leaves, logs, grass and other natural features.

Requires [UniMixins](https://github.com/LegacyModdingMC/UniMixins/releases), if [GTNH External Libs](https://github.com/GTNewHorizons/GTNHExtLib/releases) is present, will also make use of it for better performance.

---

**Important:**<br>
If you had any custom configs from versions 1.2.4 or earlier (or from the original Better Foliage mod) you will have to replicate them manually.

As of version 2.0.0 much of the mod's configurations have changed. The old config file in the located at `config/BetterFoliage.cfg` is no longer used, and instead the mod now uses a new file located at `config/BetterFoliage_LegacyEdition.cfg`.

Your old file will not be deleted, but not all configs are compatible with the new file. You can use it as a reference when replicating your custom configs or delete it.

This should be the last time a config change is ever required, as the mod now keeps its own up-to-date configs in a resourcepack, separate from the player's custom configs.

---

This mod aims to enhance the visuals of your world by adding more detail to nature related blocks.

Better Foliage - Legacy Edition is a 100% client-side mod, and does not need to be installed on the server.
It also aims to be compatible with other graphics mods, such as [Angelica](https://modrinth.com/mod/angelica) and [SwanSong](https://modrinth.com/mod/swansong).

## Features

All the features this mod adds can be individually configured and toggled based on preference by accessing the configuration menu (F8 by default).
Currently, the mod adds the following:

- **Algae:** Add algae to dirt blocks in deep water
- **Better Cactus:** Add more details to cactus blocks
- **Better Lilypad:** Enhances lilypads with roots and occasional flowers
- **Connected Grass Textures:** Full grass on block sides, as well as rendering grass in the dirt block underneath for a smoother texture transition. Also works for grass blocks covered in snow
- **Coral:** Add coral to sand blocks in deep water
- **Extra Leaves:** Increases the leaf density of Leaf Blocks. Optionally, enhances the texture of snow in leaves covered by it
- **Falling Leaves:** Leaf particle effects from the bottom of leaf blocks
- **Netherrack Vines:** Hanging vines under netherrack
- **Reeds:** Add reeds to dirt blocks in shallow water
- **Rising Souls:** Emit rising soul particle effect from the top of soul sand
- **Round Logs:** Swaps log block models for a rounded shape
- **Short Grass and Mycelium:** Add small tufts of grass or mycelium on top of appropriate blocks

Check out the [wiki](https://github.com/Kynake/BetterFoliage/wiki) for more details about, and screenshots of, each feature.

#### Why this instead of the original?
Better Foliage - Legacy Edition offers improved performance, more bugfixes and greater mod support over the 1.7.10 version of the original BetterFoliage. It also has more in-depth customization options for determining exactly which blocks fit into each of the mod's features, implemented in a manner where I can add support for more mods by default without messing with your own personal player preferences.<br>
*(If you do find a bug or a mod that is not supported, feel free to file an [issue](https://github.com/Kynake/BetterFoliage/issues/new/choose) so I can fix it)*

Some mods already supported by Better Foliage - Legacy Edition:
- Angelica
- Swansong
- Tinker's Construct
- TerraFirmaCraft
- GregTech 6
- Biomes O' Plenty
- Witchery
- ManaMetal Mod
- The Twilight Forest
- The Lord of the Rings Mod
- Et Futurum Requiem
- Everything in the GregTech New Horizons modpack

## Installation
Place the mod's jar file inside the `mods` folder of your modded Minecraft instance.
Make sure you've also installed the latest [Forge](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.7.10.html) for Minecraft 1.7.10 and [UniMixins](https://github.com/LegacyModdingMC/UniMixins/releases).

## Contributing
You may contribute to this mod by reporting any [Issues](https://github.com/Kynake/BetterFoliage/issues?q=sort%3Aupdated-desc+is%3Aissue+is%3Aopen) you find while using it or by submitting [Pull Requests](https://github.com/Kynake/BetterFoliage/pulls?q=sort%3Aupdated-desc+is%3Apr+is%3Aopen) with fixes or improvements.

In particular, it'd be great to get the project translated into more languages.

### Currently Supported Languages:
- English (en_US)
- Português (pt_BR)
- 中文 (zh_CN). OUT-OF-DATE, help wanted.
- 한국어 (ko_KR). OUT-OF-DATE, help wanted.
- Русский язык (ru_RU). OUT-OF-DATE help wanted.

To submit a pull request you should fork the project into your own GitHub account and build the project by cloning it locally and running this command in a terminal to build the initial project setup:

_(if you're using Windows, replace `./gradlew` with `.\gradlew.bat`)_

`./gradlew updateBuildScript setupDecompWorkspace`

If you use IntelliJ IDEA you should also run `./gradlew idea`, if you use Eclipse run `./gradlew eclipse`.

From this point forward you should have a working project, and should be able to run `./gradlew runClient` to test the mod in a development environment or `./gradlew build` to generate a jar file for testing in a normal modpack.

## License and Modpacks

Better Foliage - Legacy Edition is under the [MIT License](https://opensource.org/license/MIT). You may use or fork and modify this mod, or use it in modpacks, without asking for permission.
I would appreciate being informed about it, for curiosity's sake.

For more information see the [LICENSE](https://github.com/Kynake/BetterFoliage/blob/master/LICENSE) file. This readme is not a replacement for the full license text.
