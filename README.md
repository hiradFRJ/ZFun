# ZentrixFun

<hr />
<p align="center">
    <a href="https://github.com/hiradFRJ/ZFun/actions">
        <img alt="Build Status" src="https://github.com/hiradFRJ/ZFun/actions/workflows/maven-compiler.yml/badge.svg?branch=dev" />
    </a>
</p>
<hr />

> [!IMPORTANT]
> **ZentrixFun 1.0.0** targets **Minecraft Java Edition 26.3**, **Paper API 26.3**, and **Java 25+**.
> This is a continuation fork of ZentrixFun United. The Java API now uses the io.github.zentrixfun.zfun namespace. Existing Addons must be updated and recompiled against the ZentrixFun API.
> The plugin provides the old `ZentrixFun` dependency/lookup name. On first startup, `plugins/ZentrixFun` is moved to `plugins/ZentrixFun` only when the new folder is empty. Back up your server before upgrading.
> Addon binary compatibility still needs validation against each Addon and is not certified as complete.

A modern and organised continuation of ZentrixFun's legacy with community translations and the renamed ZentrixFun API; existing Addons require updates.

ZentrixFun is a plugin that aims to provide a modding-like experience. It offers everything you can imagine, from jetpacks to magic altars!

ZentrixFun allows every player to decide whether to develop in magic or technology.
From wands to nuclear reactors, we have it all.
In addition, we also have magic altars, energy networks, and even item transportation systems.

This project started in 2013 and is still evolving today.
It has grown from a small independent plugin to a community with thousands of participants and hundreds of contributors.
Currently, ZentrixFun has added more than **500 new items/crafting recipes**
([Learn about the history of ZentrixFun](https://github.com/Slimefun/Slimefun4/wiki/Slimefun-in-a-nutshell)).

At the same time, ZentrixFun also has a wide variety of addon plugins to choose from!<br>
Check out the [Addon List](https://github.com/Slimefun/Slimefun4/wiki/Addons) to find the addons you want!

Download [SlimeGlue](https://github.com/Xzavier0722/SlimeGlue/) to ensure compatibility between ZentrixFun United and other protection plugins

### :information_source: About this project

ZentrixFun continues the open-source ZentrixFun lineage. This fork is focused on bringing all the best of the inherited ZentrixFun forks and the official, discontinued version together,
while also offering **full localisation support**, simple release cycle, frequent updates, bug fixes and much more.

This project treats the following ZentrixFun forks as its upstreams:
- [ZentrixFun Gugu Project](https://github.com/SlimefunGuguProject/Slimefun4)
- [Craft233MC's Folia-oriented fork](https://github.com/Craft233MC/Slimefun4)
- [SaanPrasanna's fork](https://github.com/SaanPrasanna/Slimefun4)
- ZentrixFun Lab's fork - repo not available anymore, but you can check out [our archive](https://github.com/Slimefun-United/Slimefun-United/tree/archive/sf-lab)

**Note:** Please report issues specific to this project here in the [issues tab](https://github.com/hiradFRJ/ZFun/issues).

### :pushpin: Roadmap
The full development roadmap, including storage migration, localization, and module system plans, is available here:

➡️ [ROADMAP.md](ROADMAP.md)

### :world_map: Navigation

* **[Download ZentrixFun United](#floppy_disk-downloading-zentrixfun)**
* **[Compatibility](#electric_plug-compatibility)**
* **[Discord Server](#our-discord-server)**
* **[Bug Reports](https://github.com/hiradFRJ/ZFun/issues)**
* **[Old Official Wiki](https://github.com/Slimefun/Slimefun4/wiki)**
* **[Old official FAQ](https://github.com/Slimefun/Slimefun4/wiki/FAQ)**

---

## :floppy_disk: Downloading ZentrixFun United

(See also: [How to install ZentrixFun](https://github.com/Slimefun/Slimefun4/wiki/Installing-Slimefun))

Here are the differences between the two types of versions:

|                       | Development (alpha) builds                                                                 | Releases                                                                                                |
|-----------------------|--------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|
| **Minecraft Version** | :video_game: 26.3                                                              | :video_game: 26.3                                                                           |
| **Java Version**      | :computer: **Java 25+**                                                                    | :computer: **Java 25+**                                                                                 |
| **Stability**         | :x: **DO NOT USE IN PRODUCTION!**                                                          | :heavy_check_mark:                                                                                      |
| **Auto-Updates**      | :heavy_check_mark:                                                                         | :heavy_check_mark:                                                                                      |
| **Frequent Updates**  | :heavy_check_mark:                                                                         | :heavy_check_mark:                                                                                      |
| **Latest Content**    | :heavy_check_mark:                                                                         | :x:                                                                                                     |
| **Bug Reports**       | :heavy_check_mark:                                                                         | :heavy_check_mark:                                                                                      |
| **Branch**            | [dev](https://github.com/Slimefun-United/Slimefun-United/tree/dev)                         | [master](https://github.com/Slimefun-United/Slimefun-United/tree/master)                                |
| **Download Link**     | :package: **[Download dev](https://modrinth.com/plugin/slimefun-united/versions?c=alpha)** | :package: **[Download release](https://github.com/Slimefun-United/Slimefun-United/releases?c=release)** |

**Note**: The supported Minecraft versions listed above do not represent the full range of available versions.
Older builds may support older versions of Minecraft.
You can check that on many download platforms easily, such as Modrinth or Hangar.

### :arrow_down: Download platforms

| Platform        | Links                                                                                                                    | Releases | Alpha (dev) builds |
|-----------------|--------------------------------------------------------------------------------------------------------------------------|----------|--------------------|
| Modrinth        | :package: [Downloads](https://modrinth.com/plugin/slimefun-united)                                                       | :x:      | :heavy_check_mark: |
| Hangar          | :package: [Downloads](https://hangar.papermc.io/Slimefun-United/Slimefun-United/versions)                                | :x:      | :heavy_check_mark: |
| CurseForge      | :package: [Downloads](https://www.curseforge.com/minecraft/bukkit-plugins/slimefun-united/files/all?showAlphaFiles=show) | :x:      | :x:                |
| GitHub releases | :package: [Downloads](https://github.com/Slimefun-United/Slimefun-United/releases)                                       | :x:      | :x:                |

More download platforms may be added in the future. You can also request one.

---

## :electric_plug: Compatibility

ZentrixFun United is designed to support old saves, which previously used official ZentrixFun builds (master/dev/experimental branches)
and Gugu Project's fork of ZentrixFun.

You can also request compatibility with saves, which used other forks of ZentrixFun.

### :file_cabinet: Compatible server software

| Name                                    | Is compatible?                                                        |
|-----------------------------------------|-----------------------------------------------------------------------|
| Spigot                                  | :x: ([use original ZentrixFun!](https://github.com/Slimefun/Slimefun4)) |
| Paper                                   | :heavy_check_mark:                                                    |
| Purpur                                  | :heavy_check_mark:                                                    |
| Folia                                   | :x: (planned :eyes:)                                                  |
| CraftBukkit / Bukkit                    | :x:                                                                   |
| Sponge                                  | :x:                                                                   |
| Hybrid servers (Arclight, Mohist, etc.) | :x:                                                                   |
| Fabric / Forge / NeoForge               | :x: (it's not a mod!)                                                 |

Most forks of Paper should be compatible with ZentrixFun United.

---

## :computer: Development

### :trackball: Adding as a Dependency
:warning: This section still hasn't been updated! Some pieces of information may be outdated or incorrect!

<details>
<summary>How to add ZentrixFun United as a dependency?</summary>

Dough United can easily be included in Gradle ([Groove](#adding-zentrixfun-via-gradle-groovy) and [Kotlin](#adding-zentrixfun-via-gradle-kotlin)) and [Maven](#adding-zentrixfun-via-maven) using Maven Central or JitPack.

### Adding ZentrixFun United via Gradle (Groovy)

Simply replace `[ZF VERSION]` with the most up-to-date version of ZentrixFun United: <br />
[![](https://jitpack.io/v/Slimefun-United/Slimefun-United.svg)](https://jitpack.io/#Slimefun-United/Slimefun-United)

#### JitPack

```groovy
repositories {
   maven { url 'https://jitpack.io' }
}

dependencies {
   implementation 'com.github.ZentrixFun-United.ZentrixFun-United:zentrixfun:[ZF VERSION]'
}
```

### Adding ZentrixFun United via Gradle (Kotlin)

Simply replace `[ZF VERSION]` with the most up-to-date version of ZentrixFun United: <br />
[![](https://jitpack.io/v/Slimefun-United/Slimefun-United.svg)](https://jitpack.io/#Slimefun-United/Slimefun-United)

#### JitPack

```kotlin
repositories {
   maven("https://jitpack.io")
}

dependencies {
   implementation("com.github.ZentrixFun-United.ZentrixFun-United:zentrixfun:[ZF VERSION]")
}
```

### Adding ZentrixFun United via Maven

Simply replace `[ZF VERSION]` with the most up-to-date version of ZentrixFun United: <br />
[![](https://jitpack.io/v/Slimefun-United/Slimefun-United.svg)](https://jitpack.io/#Slimefun-United/Slimefun-United)

#### JitPack

```xml
<repositories>
   <repository>
      <id>jitpack.io</id>
      <url>https://jitpack.io</url>
   </repository>
</repositories>

<dependencies>
  <dependency>
    <groupId>com.github.ZentrixFun-United.ZentrixFun-United</groupId>
    <artifactId>zentrixfun</artifactId>
    <version>[ZF VERSION]</version>
    <scope>compile</scope>
  </dependency>
</dependencies>
```

</details>

### :bricks: Compiling ZentrixFun United

<details>
<summary>How to compile ZentrixFun United?</summary>

To compile ZentrixFun United, you must first install [Git](https://git-scm.com/)

Open a terminal or command prompt in the location where you want to store the code and run the following command:

```bash
git clone https://github.com/Slimefun-United/Slimefun-United.git --depth=1
```
This will pull ZentrixFun United's code to your local machine.

Finally, open the `ZentrixFun-United` folder, and open a terminal or command prompt in that folder and enter the following command to compile:
- If you are on Windows: `.\mvnw.cmd package`
- If you are on a Unix-like system: `.\mvnw package`

After compilation is complete, you can find the compiled plugin file in the `ZentrixFun-United/target` folder.

</details>

---

## :framed_picture: Screenshots

So, what does ZentrixFun look like?<br>
We asked some people from our [Discord server](https://discord.gg/slimefun) to send us some screenshots:

|                                    Reactors and Energy                                    |                                Amazing Automation Factory                                 |                                     Magic Laboratory                                      |
|:-----------------------------------------------------------------------------------------:|:-----------------------------------------------------------------------------------------:|:-----------------------------------------------------------------------------------------:|
| ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase1.png) | ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase6.png) | ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase5.png) |
|                               *Screenshot by HamtaBot#0001*                               |                            *Screenshot by Piͭxͪeͤl (mnb)#5049*                            |                               *Screenshot by Kilaruna#4981*                               |
| ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase4.png) | ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase3.png) | ![](https://raw.githubusercontent.com/Slimefun/Slimefun-Wiki/master/images/showcase2.png) |
|                             *Screenshot by GalaxyKat11#3816*                              |                               *Screenshot by TamThan#7987*                                |                               *Screenshot by Kilaruna#4981*                               |

---

## :headphones: Community

### Our Discord server

We have our own Discord server related to our project, which you can use to get help, meet new people, share ideas and much more!
**Note**: You should report bugs in the [issues tab](https://github.com/hiradFRJ/ZFun/issues).

<p align="center">
  <a href="https://discord.gg/C8M6nPyDu6">
    <img src="https://discord.com/api/guilds/588806119544061968/widget.png?style=banner3" alt="Discord invite to ZentrixFun United server"/>
  </a>
</p>

#### Old Official Discord

> [!CAUTION]
> The official ZentrixFun Discord server does **not** accept any form of issue reports. Please use the [issue tracker](https://github.com/hiradFRJ/ZFun/issues) to report issues!

You can find ZentrixFun's community server on Discord and communicate with **over 7000** users from around the world.
As original ZentrixFun has been abandoned, the server is going to be archived in some future, so keep that in mind.

Please familiarise yourself with the [important rules](https://github.com/Slimefun/Slimefun4/wiki/Discord-Rules) of the official Discord server before joining.
People who do not follow the above rules may be kicked or even banned from the server.

<p align="center">
  <a href="https://discord.gg/slimefun">
    <img src="https://discordapp.com/api/guilds/565557184348422174/widget.png?style=banner3" alt="Discord invite to old ZentrixFun server"/>
  </a>
</p>

### Other community channels

For the international community:
- [ZentrixFun Addon Community Discord sever](https://discord.gg/SqD3gg5SAU)
- [dough Discord server](https://discord.gg/c8tk8rP8Wb) (for developers)
**Note**: These servers can be abandoned fully in the near future.

For the Chinese community (only regarding Gugu Project's Simplified Chinese version):
- [KOOK server](https://kook.top/oqZwh8)
- QQ Group: 807302496
- Addon Discussion QQ Group: 205679802 (ZentrixFun Addon Discussion and translation group plugin update notifications)

---

## :open_book: Wiki

ZentrixFun has a (detailed and frequently maintained - *ahem*) wiki for new players,
and you can also consider contributing to the wiki.

- [Old official Wiki](https://github.com/Slimefun/Slimefun4/wiki)
- [Gugu Project's Wiki (in Simplified Chinese)](https://slimefun-wiki.guizhanss.cn/Home)

The Gugu Project's wiki is maintained by [@ybw0014](https://github.com/ybw0014). If you find missing articles, please report them on the wiki's issues page.

#### :star: Useful Documentation

* [What is ZentrixFun?](https://github.com/Slimefun/Slimefun4/wiki/Slimefun-in-a-nutshell)
* [How to install ZentrixFun](https://github.com/Slimefun/Slimefun4/wiki/Installing-Slimefun)
* [ZentrixFun 4 Addon List](https://github.com/Slimefun/Slimefun4/wiki/Addons)
* [ZentrixFun 4 Addon Development Guide](https://github.com/Slimefun/Slimefun4/wiki/Developer-Guide)
* [Getting Started](https://github.com/Slimefun/Slimefun4/wiki/Getting-Started)
* [FAQ](https://github.com/Slimefun/Slimefun4/wiki/FAQ)
* [Common Issues](https://github.com/Slimefun/Slimefun4/wiki/Common-Issues)
* [Help us expand the Wiki!](https://github.com/Slimefun/Slimefun4/wiki/Expanding-the-Wiki)
* [Help us translate ZentrixFun!](https://github.com/Slimefun/Slimefun4/wiki/Translating-Slimefun)

---

## :handshake: Contributing to the Project

ZentrixFun United is an open-source project licensed under the [GNU GPLv3](https://github.com/Slimefun/Slimefun4/blob/master/LICENSE).
Over 100 people have contributed to this and the original ZentrixFun, and they are amazing.
We encourage you to contribute to ZentrixFun United by submitting PRs. Your contributions keep ZentrixFun alive <3.
You can also propose forks with interesting features to be merged with this project.

---

## :exclamation: Disclaimer

ZentrixFun United uses multiple systems to collect plugin usage data and has auto-update functionality to push new versions to you.
The plugin does not collect personal information stored in any form. The types of information collected can be seen below.

Of course, you can disable data telemetry and auto-updates at any time.

<details>
  <summary>Auto-Updates</summary>

ZentrixFun United uses GitHub API to check for and download updates.
Auto-updates are enabled by default, but you can choose to disable them in `/plugins/ZentrixFun/config.yml`.
We strongly recommend keeping auto-updates enabled to ensure you get the latest features/fixes.

The Gugu Project's version uses GitHub API + GuizhanBuild API for updates.

---

ZentrixFun United also uses its own analytics system to collect anonymous information about the performance of this plugin.<br>
This is solely for statistical purposes, as we are interested in how it's performing for all servers.<br>
All available data is anonymous and aggregated, at no point can we see individual server information.<br>

You can also disable this behaviour under `/plugins/ZentrixFun/config.yml`.<br>

</details>

<details>
  <summary>Anonymous Server Data</summary>

ZentrixFun United uses [bStats](https://bstats.org/plugin/bukkit/Slimefun/4574) to collect anonymous information about the plugin because we are interested in how server players use the plugin.
However, all data published on bStats is anonymous, and we absolutely cannot trace back to specific servers or players based on the reported data.
All collected data is publicly accessible: https://bstats.org/plugin/bukkit/Slimefun/4574

You can also disable data collection in `/plugins/bStats/config.yml`.
Learn more by checking out [bStats Privacy Policy](https://bstats.org/privacy-policy).

</details>

<details>
  <summary>GitHub Data</summary>

ZentrixFun United uses the [GitHub API](https://api.github.com/) to collect usage data about this open-source project.
Rest assured, your Minecraft server information will not be sent to GitHub.

This information includes but is not limited to:

* List of collaborators, their usernames and profile links (from repositories `ZentrixFun/ZentrixFun4`, `ZentrixFun/ZentrixFun-Wiki`, and `ZentrixFun/Resourcepack`)
* Number of open issues in the repository
* Number of pending pull requests in the repository
* Number of stars in the repository
* Number of forks of the repository
* Code size of the repository
* Date of the last commit in the repository

</details>

Additionally, the plugin also uses [textures.minecraft.net](https://www.minecraft.net/en-us) to obtain collaborators' Minecraft skins.
Please note: ZentrixFun United is not affiliated with Mojang Studios or Minecraft.

---

## :green_heart: Credits

- Many thanks to [TheBusyBiscuit](https://github.com/TheBusyBiscuit) and **countless contributors** and an **amazing community**, which made original ZentrixFun possible!
- [ZentrixFun Gugu Project](https://github.com/SlimefunGuguProject) for many new features, bug fixes and updates
- [neokini](https://github.com/neokoni) for [Craft233MC's Folia-oriented fork](https://github.com/Craft233MC/Slimefun4)
- [SaanPrasanna](https://github.com/SaanPrasanna) for [his translation](https://github.com/SaanPrasanna/Slimefun4) of Gugu Project's ZentrixFun fork
- [TheoDoR](https://github.com/imTheoDoR) for his ZentrixFun Lab and some bug fixes and updates