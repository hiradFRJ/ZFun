# 2. Merge with Gugu Project

Date: 2025-12-27
Last update: 2026-01-30

## Status

Done

## Context

Because original development of ZentrixFun has been very slow in the past months, Gugu Project started to add
new features to their fork, they also stopped to merge changes from the original ZentrixFun a few months before
its official abandonment.

### Gugu Project's additions

* New storage types (SQLite, MySQL, PostgreSQL)
* A few new commands:
  * /zf id
  *  /zf reload
  *  /zf blockdata
  *  /zf banitem
  *  /zf unbanitem
  *  /zf cleardata

## Technical details

The merge happened in [commit `68d500f`](https://github.com/Slimefun-United/Slimefun-United/commit/68d500f2a98af5df7796fa8ac1d4ee15db57c405).

The merge was between the latest commit from the `experimental` branch of original ZentrixFun and the Gugu Project's `dev`.
It seemed like most conflicts were easy to resolve, however there were a few problematic classes, which needed more attention.
I tried to test all features of ZentrixFun after it the best I could, however it is likely there still are some minor bugs caused by it.

This basically means ZentrixFun has now one, common point in history
between the official experimental branch (with some updates and changes on top of it)
and Gugu Project's version (but with English translation on top if it).

The merge commit was originally planned to be split into a few smaller chunks
but due to Git's design, I just wasn't able to get it to work in a satisfying way.

Instead, I'll list the way it was supposed to be split:
- io.github.zentrixfun.zfun:
    - API
    - Core
    - Implementation
    - Integrations
    - Storage
    - Utils
- me.mrCookieSlime
- io.github.zentrixfun.zfun.internal.norain
- io.github.zentrixfun.zfun.internal.xzavier
- io.github.zentrixfun.zfun.internal.guizhanss
- Resources
- Remaining files in project's root

I list it here since this might be of some use in the future and even if it's not,
I don't want it to go to waste.

## Bugs

Checked issues have been resolved.

### Priority
- [x] Generators do not work!
- [x] Elemental staffs do not work (Multitool does)
- [ ] Data conversion gives warnings

### Minor
- [ ] When an Auto Enchanter is processing items, breaking it will drop nothing
- [ ] When an Auto Enchanter is processing items, turning the server off during that time will remove these items and progress
- [ ] When all slots in a generator are full, it's possible to put items into output using Shift + click on a specific item

## Important files

Problematic files during the merge, which are likely to cause issues (from high risk to low risk):

- `src/main/java/io/github/thebusybiscuit/zentrixfun4/implementation/setup/ZentrixFunItemSetup.java`

- `src\main\java\io\...\thebusybiscuit\zentrixfun4\utils\ZentrixFunUtils.java`
- `src\main\java\io\...\zentrixfun4\api\player\PlayerProfile.java`
- `src\main\java\io...\thebusybiscuit\zentrixfun4\core\ZentrixFunRegistry.java`
- `src\main\java\...zentrixfun4\core\commands\ZentrixFunTabCompleter.java`
- `src\main\java\io\github...zentrixfun4\core\networks\cargo\ItemFilter.java`
- `src\main\java\io\...zentrixfun4\core\networks\cargo\CargoUtils.java`
- `src\main\java\io\...\core\networks\cargo\CargoNetworkTask.java`
- `src\main\java\io\github...zentrixfun4\core\networks\cargo\CargoNet.java`
- `src\main\java\...\implementation\listeners\DebugFishListener.java`
- `src\main\java\io\...\implementation\items\tools\ExplosiveTool.java`
- `src\main\java\io\...\items\electric\gadgets\MultiTool.java`
- `src\main\java\...\machines\accelerators\TreeGrowthAccelerator.java`

- `src\main\java\io\...\implementation\tasks\armor\RadiationTask.java`
- `src\main\java\io\...\core\networks\cargo\ItemStackAndInteger.java`