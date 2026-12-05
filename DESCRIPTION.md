# ZentrixFun

ZentrixFun 1.0.0 is a Paper plugin for Minecraft Java Edition 26.3, built for Java 25 or newer. It continues an established open-source Minecraft technology and automation project under the ZentrixFun name.

The project includes machines, energy systems, item transportation, storage, tools, magic-themed crafting systems, and an extensible Java API.

**Commands:** `/zentrixfun`, `/zfun`, `/zf`

**Permissions:** `zentrixfun.*`

**Java API package:** `io.github.zentrixfun.zfun`

This release changes the Java API namespace. Addons compiled against the previous package names must be updated and recompiled. Existing server data should be backed up before upgrading; the plugin performs a guarded migration of its old persistent storage directory when the new destination does not already exist.

The current JAR is available from the [GitHub Actions build artifacts](https://github.com/hiradFRJ/ZFun/actions/workflows/full-rebrand.yml). Public marketplace listings have not been configured yet.

ZentrixFun is distributed under the GNU GPLv3. The codebase is derived from the Slimefun open-source lineage; see [README.md](README.md) and [LICENSE](LICENSE) for attribution and licensing information.
