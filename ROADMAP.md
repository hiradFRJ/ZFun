# ZentrixFun — Project Roadmap

This document outlines the development direction for **ZentrixFun**.

## 1. Stability and storage

- Validate the guarded migration from previous storage directories.
- Add consistency checks for player, block, and chunk data.
- Test SQLite, MySQL, and PostgreSQL storage backends.
- Improve logging and error handling around data migration.

## 2. Localization

- Complete item, message, and GUI localization.
- Add translation fallback behavior.
- Keep translation keys consistent across commands, menus, and item descriptions.

## 3. Module system

- Separate optional features into maintainable modules.
- Add clear dependency checks between modules.
- Allow server owners to enable or disable supported modules safely.

## 4. Server compatibility

- Test supported Paper builds for Minecraft 26.3.
- Audit scheduler and region-thread behavior before claiming Folia support.
- Keep compatibility declarations aligned with automated and manual test results.

## 5. API and addon ecosystem

- Document the `io.github.zentrixfun.zfun` API namespace.
- Publish addon migration guidance for the new `ZentrixFunAddon` entry point.
- Mark stable public API and internal implementation packages clearly.
- Test external integrations independently.

## 6. Documentation and release process

- Maintain installation and upgrade instructions.
- Publish reproducible build artifacts.
- Add a release checklist covering server startup, commands, item registration, storage migration, and addon integration.

## Historical attribution

The codebase descends from the Slimefun open-source project lineage. Historical upstream implementations and documentation are credited in [README.md](README.md).
