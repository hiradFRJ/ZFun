# ZentrixFun

**ZentrixFun 1.0.0** is a Paper plugin for **Minecraft Java Edition 26.3**. It continues the open-source codebase with a new project identity, a renamed Java API, and ZentrixFun-specific commands and permissions.

[![Build](https://github.com/hiradFRJ/ZFun/actions/workflows/build-jar.yml/badge.svg?branch=feature/zentrixfun-1.0.0-mc26.3)](https://github.com/hiradFRJ/ZFun/actions)

## Requirements

- Minecraft Java Edition **26.3**
- Paper **26.3**
- Java **25 or newer**

## Download

The current build is distributed as a GitHub Actions artifact:

- [Latest ZentrixFun build](https://github.com/hiradFRJ/ZFun/actions/workflows/full-rebrand.yml)

Open the successful run, then download the artifact named **ZentrixFun-1.0.0-Minecraft-26.3**. Marketplace listings and a tagged public release have not been configured yet.

## Installation

1. Stop the server and make a backup of your world and plugin data.
2. Place `ZentrixFun-1.0.0.jar` in the server's `plugins` directory.
3. Start the server with Paper 26.3 and Java 25 or newer.
4. Review the generated ZentrixFun configuration before using the server.

Do not run two competing forks of the same item system on one server. Existing plugin data should be backed up before changing builds.

## Commands and permissions

The root command is `/zentrixfun`. It also accepts `/zfun` and `/zf`.

All plugin permission nodes use the `zentrixfun.*` namespace. The exact nodes are declared in [plugin.yml](src/main/resources/plugin.yml).

## Developer API

ZentrixFun's Java packages use:

```java
io.github.zentrixfun.zfun
```

The main plugin class is `io.github.zentrixfun.zfun.implementation.ZentrixFun`, and the addon entry-point interface is `ZentrixFunAddon`.

This is a breaking API namespace change. Addons compiled against the previous Java packages must be updated and recompiled against the ZentrixFun API. Compatibility with each individual addon must be tested separately.

## Data migration

The plugin keeps the serialized item metadata keys and database field names needed to read existing server data. On startup, the former persistent storage directory is moved to the ZentrixFun storage directory only when the destination does not already exist. If both directories exist, automatic migration is skipped to avoid overwriting data.

Always make a backup before upgrading. Do not delete the old data directory until you have verified the new server installation.

## Building from source

Requirements: Git, Maven (or the included Maven Wrapper), and JDK 25.

```bash
git clone https://github.com/hiradFRJ/ZFun.git
cd ZFun
git checkout feature/zentrixfun-1.0.0-mc26.3
./mvnw clean package
```

On Windows, run:

```powershell
.\mvnw.cmd clean package
```

The packaged plugin is written to:

```
target/ZentrixFun-1.0.0.jar
```

## External integrations

The project uses external libraries for utility functions and optional integrations. In particular, Dough and SlimefunCompLib are third-party dependencies; the Cargo events and SlimeGlue compatibility interface remain under their upstream package/API names. Those names are not ZentrixFun branding.

## Upstream attribution and license

ZentrixFun is derived from the Slimefun code lineage and incorporates work from its upstream projects and contributors. Historical upstream references are retained here for attribution and technical context:

- [Slimefun 4](https://github.com/Slimefun/Slimefun4)
- [Slimefun United](https://github.com/Slimefun-United/Slimefun-United)
- [Gugu Project](https://github.com/SlimefunGuguProject/Slimefun4)
- [Craft233MC fork](https://github.com/Craft233MC/Slimefun4)
- [SaanPrasanna fork](https://github.com/SaanPrasanna/Slimefun4)

This project is distributed under **GNU General Public License v3.0**. See [LICENSE](LICENSE) for the full license text. Please retain the upstream attribution and license notices when redistributing source or binary builds.

## Support and contributions

- [Report a bug or request a feature](https://github.com/hiradFRJ/ZFun/issues)
- [Open a pull request](https://github.com/hiradFRJ/ZFun/pulls)
- [View the project roadmap](ROADMAP.md)
