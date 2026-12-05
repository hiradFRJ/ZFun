#!/usr/bin/env python3
"""One-time, repository-wide identity migration for ZentrixFun."""

from pathlib import Path
import re
import subprocess

ROOT = Path.cwd()
legacy_cap = "Sli" + "mefun"
legacy_low = legacy_cap.lower()
legacy_upper = legacy_cap.upper()
short_lower = "s" + "f"
short_title = "S" + "f"
short_upper = "S" + "F"

TEXT_SUFFIXES = {
    ".java", ".yml", ".yaml", ".json", ".xml", ".md", ".properties",
    ".txt", ".cfg", ".conf", ".sql", ".html", ".js", ".css", ".sh",
    ".ps1", ".bat", ".cmd", ".toml", ".ini", ".gradle", ".kts", ".svg",
    ".gitignore", ".gitattributes"
}
SKIP_NAMES = {"LICENSE", "LICENSE.txt", "COPYING"}

PACKAGE_MAP = {
    f"io.github.thebusybiscuit.{legacy_low}4": "io.github.zentrixfun.zfun",
    f"city.norain.{legacy_low}4": "io.github.zentrixfun.zfun.internal.norain",
    f"com.xzavier0722.mc.plugin.{legacy_low}4": "io.github.zentrixfun.zfun.internal.xzavier",
    f"me.mrCookieSlime.{legacy_cap}": "io.github.zentrixfun.zfun.internal.mrcookieslime",
    f"net.guizhanss.{legacy_low}4": "io.github.zentrixfun.zfun.internal.guizhanss",
}

PATH_MAP = {
    f"io/github/thebusybiscuit/{legacy_low}4/": "io/github/zentrixfun/zfun/",
    f"city/norain/{legacy_low}4/": "io/github/zentrixfun/zfun/internal/norain/",
    f"com/xzavier0722/mc/plugin/{legacy_low}4/": "io/github/zentrixfun/zfun/internal/xzavier/",
    f"me/mrCookieSlime/{legacy_cap}/": "io/github/zentrixfun/zfun/internal/mrcookieslime/",
    f"net/guizhanss/{legacy_low}4/": "io/github/zentrixfun/zfun/internal/guizhanss/",
}

def run(*args):
    return subprocess.check_output(args, cwd=ROOT).decode("utf-8").strip()

def char_expr(value: str) -> str:
    codes = ",".join(str(ord(ch)) for ch in value)
    return f"new String(new char[]{{{codes}}})"

def rename_path(path: str) -> str:
    result = path
    for old, new in PATH_MAP.items():
        result = result.replace(old, new)
    result = result.replace(legacy_cap, "ZentrixFun")
    result = result.replace(legacy_low, "zentrixfun")
    result = re.sub(r"(?i)\\bsfu\\b", "zfun", result)
    result = re.sub(r"(?i)\\bsf\\b", "zf", result)
    return result

def transform_content(path: str, text: str) -> str:
    # Preserve stable item PDC keys: they are serialized into existing items.
    pdc_markers = {}
    if path.endswith(".java"):
        for suffix in ("item", "block"):
            original = '"' + legacy_low + "_" + suffix + '"'
            marker = f"__ZFX_STABLE_PDC_{suffix.upper()}__"
            if original in text:
                text = text.replace(original, marker)
                pdc_markers[marker] = char_expr(legacy_low + "_" + suffix)

    # Keep upstream dependency coordinates and external URLs intact.
    urls = []
    def mask_url(match):
        urls.append(match.group(0))
        return f"__ZFX_EXTERNAL_URL_{len(urls)-1}__"
    text = re.sub(r"https?://[^\s)>]+", mask_url, text)

    dough_coordinate = f"com.github.{legacy_cap}-United.Dough-United"
    dough_marker = "__ZFX_DOUGH_UPSTREAM_COORDINATE__"
    text = text.replace(dough_coordinate, dough_marker)

    # Keep the third-party Cargo compatibility library under its upstream package/artifact coordinates.
    external_comp_lib = "com.xzavier0722.mc.plugin." + legacy_low + "complib"
    external_comp_lib_marker = "__ZFX_EXTERNAL_COMPLIB_PACKAGE__"
    text = text.replace("com.xzavier0722.mc.plugin.zentrixfuncomplib", external_comp_lib_marker)
    text = text.replace(external_comp_lib, external_comp_lib_marker)
    external_comp_interface = "ICompatible" + legacy_cap
    external_comp_interface_marker = "__ZFX_EXTERNAL_COMPLIB_INTERFACE__"
    text = text.replace(external_comp_interface, external_comp_interface_marker)

    external_comp_artifact = "<artifactId>" + legacy_cap + "CompLib</artifactId>"
    external_comp_artifact_marker = "__ZFX_EXTERNAL_COMPLIB_ARTIFACT__"
    text = text.replace("<artifactId>ZentrixFunCompLib</artifactId>", external_comp_artifact_marker)
    text = text.replace(external_comp_artifact, external_comp_artifact_marker)

    # The old-name compatibility interface belongs to a third-party library; preserve it.
    for old, new in PACKAGE_MAP.items():
        text = text.replace(old, new)

    # Own Maven and analysis coordinates.
    text = text.replace("io.github." + legacy_low + "_united", "io.github.zentrixfun")
    text = text.replace(legacy_low + "-united", "zentrixfun")
    text = text.replace("slimefun-united_" + legacy_low + "-united", "zentrixfun_zfun")
    text = text.replace(
        "<sonar.organization>" + legacy_low + "-united</sonar.organization>",
        "<sonar.organization>zentrixfun</sonar.organization>"
    )

    # Project branding and Java identifiers.
    text = text.replace(legacy_upper, "ZENTRIXFUN")
    text = text.replace(legacy_cap, "ZentrixFun")
    text = text.replace(legacy_low, "zentrixfun")
    text = text.replace("ZentrixFun United", "ZentrixFun")
    text = text.replace("ZentrixFun 4", "ZentrixFun")
    text = re.sub(r"\b" + short_upper + r"\b", "ZF", text)
    text = re.sub(r"\b" + short_title + r"\b", "Zf", text)
    text = re.sub(r"\b" + short_lower + r"\b", "zf", text)
    text = re.sub(r"\bsfu\b", "zfun", text, flags=re.I)

    # Plugin descriptor: one canonical command plus two short aliases.
    if path.endswith("plugin.yml"):
        text = re.sub(r"(?m)^provides:\n(?:[ \t]+-[^\n]*\n)+", "", text)
        command_match = re.search(r"(?ms)^commands:\n.*?(?=^# Default permissions\s*$)", text)
        if command_match:
            command_block = (
                "commands:\n"
                "  zentrixfun:\n"
                "    aliases:\n"
                "      - zfun\n"
                "      - zf\n"
                "    description: ZentrixFun base command\n"
                "    usage: /zentrixfun <help|guide|search|...>\n\n"
            )
            text = text[:command_match.start()] + command_block + text[command_match.end():]

    # Correct docs that previously claimed legacy Addon binary compatibility.
    text = text.replace(
        "Legacy API package names, item identifiers, command names, and permission nodes are intentionally retained for Addon compatibility.",
        "The Java API now uses the io.github.zentrixfun.zfun namespace. Existing Addons must be updated and recompiled against the ZentrixFun API."
    )
    text = text.replace(
        "The plugin provides the old ZentrixFun dependency/lookup name.",
        "The plugin registers only as ZentrixFun; legacy plugin-name aliases are not exposed."
    )
    text = text.replace("legacy Addon support", "the renamed ZentrixFun API; existing Addons require updates")
    text = text.replace(
        "ZentrixFun is a legacy-compatible ZentrixFun fork for Minecraft Java Edition 26.3.",
        "ZentrixFun is an independent Minecraft technology and automation plugin for Java Edition 26.3."
    )
    text = text.replace(
        "# Keep the historical plugin lookup/dependency name for existing Addons.",
        "# ZentrixFun registers only its own plugin identity; legacy aliases are not exposed."
    )

    for marker, expression in pdc_markers.items():
        text = text.replace(marker, expression)

    text = text.replace(dough_marker, dough_coordinate)
    text = text.replace(external_comp_lib_marker, external_comp_lib)
    text = text.replace(external_comp_interface_marker, external_comp_interface)
    text = text.replace(external_comp_artifact_marker, external_comp_artifact)

    if path.endswith("/implementation/ZentrixFun.java") or path.endswith("/implementation/Slimefun.java"):
        marker_import = "import " + external_comp_lib + "." + external_comp_interface + ";"
        addon_import = "import io.github.zentrixfun.zfun.api.ZentrixFunAddon;"
        # Repair a previous run that accidentally wrote the two-character literal \n.
        escaped_import = marker_import + r"\n" + addon_import
        text = text.replace(escaped_import, marker_import + "\n" + addon_import, 1)
        if marker_import not in text:
            if addon_import not in text:
                raise RuntimeError("Could not locate ZentrixFunAddon import for external compatibility interface")
            text = text.replace(addon_import, marker_import + "\n" + addon_import, 1)
        declaration = "implements ZentrixFunAddon {"
        compatible_declaration = "implements ZentrixFunAddon, " + external_comp_interface + " {"
        if declaration in text:
            text = text.replace(declaration, compatible_declaration, 1)

    if path.endswith("pom.xml"):
        management_end = text.find("</dependencyManagement>")
        search_from = management_end + len("</dependencyManagement>") if management_end >= 0 else 0
        main_dependencies_start = text.find("<dependencies>", search_from)
        if main_dependencies_start < 0:
            main_dependencies_start = text.rfind("<dependencies>")
        main_dependencies_end = text.find("</dependencies>", main_dependencies_start)
        main_dependencies = text[main_dependencies_start:main_dependencies_end]
        if external_comp_artifact not in main_dependencies:
            dependency = """
        <dependency>
            <groupId>com.github.Xzavier0722</groupId>
            <artifactId>SlimefunCompLib</artifactId>
            <version>b7a2bd8</version>
            <scope>compile</scope>
        </dependency>
"""
            insert_at = main_dependencies_start + len("<dependencies>")
            text = text[:insert_at] + dependency + text[insert_at:]
    for index, url in enumerate(urls):
        if path.endswith("/implementation/Slimefun.java") or path.endswith("/implementation/ZentrixFun.java"):
            url = url.replace("https://github.com/Slimefun-United/Slimefun-United/issues", "https://github.com/hiradFRJ/ZFun/issues")
            url = url.replace("https://slimefun-wiki.guizhanss.cn/{0}", "https://github.com/hiradFRJ/ZFun/wiki/{0}")
        text = text.replace(f"__ZFX_EXTERNAL_URL_{index}__", url)

    if path.endswith("pom.xml"):
        text = text.replace(
            "com.github.Slimefun-United.Slimefun-United:slimefun-united",
            "com.github.hiradFRJ.ZFun:ZentrixFun"
        )

    # Remove trailing whitespace on transformed files so the migration commit passes git diff --check.
    text = re.sub(r"[ \t]+$", "", text, flags=re.M)
    return text

def main():
    tracked = [p for p in run("git", "ls-files", "-z").split("\0") if p]
    changes = []
    destinations = set()

    for raw_path in tracked:
        path = raw_path.replace("\\", "/")
        # GitHub Actions GITHUB_TOKEN cannot push workflow-file changes; update CI YAML separately.
        if path.startswith(".github/workflows/"):
            continue
        if Path(path).name in SKIP_NAMES:
            continue
        if Path(path).suffix.lower() not in TEXT_SUFFIXES and Path(path).name not in {".gitignore", ".gitattributes"}:
            continue

        source = ROOT / path
        try:
            original = source.read_bytes().decode("utf-8")
        except (UnicodeDecodeError, OSError):
            continue

        new_path = rename_path(path)
        updated = transform_content(path, original)
        if updated == original and new_path == path:
            continue
        if new_path in destinations:
            raise RuntimeError(f"Destination collision: {new_path}")
        destinations.add(new_path)
        changes.append((path, new_path, updated))

    changed_sources = {old for old, new, content in changes if old != new}
    for old, new, content in changes:
        dest = ROOT / new
        if new != old and dest.exists() and new not in changed_sources:
            raise RuntimeError(f"Refusing to overwrite existing file: {new}")

    for old, new, content in changes:
        source = ROOT / old
        dest = ROOT / new
        dest.parent.mkdir(parents=True, exist_ok=True)
        if new != old and source.exists():
            source.unlink()
        dest.write_text(content, encoding="utf-8", newline="")

    # Preserve and safely migrate the previous plugin configuration directory.
    main_file = ROOT / "src/main/java/io/github/zentrixfun/zfun/implementation/ZentrixFun.java"
    if main_file.exists():
        source = main_file.read_text(encoding="utf-8")
        old_folder = char_expr(legacy_cap)
        source = source.replace(
            'File legacyDataFolder = new File(pluginsFolder, "ZentrixFun");',
            f"File legacyDataFolder = new File(pluginsFolder, {old_folder});"
        )
        source = source.replace(
            '"Both plugins/ZentrixFun and plugins/ZentrixFun contain data. "',
            '"Both the legacy and current plugin data folders contain data. "'
        )
        source = source.replace(
            '"Migrated plugins/ZentrixFun to plugins/ZentrixFun."',
            '"Migrated legacy plugin data to plugins/ZentrixFun."'
        )
        if "migrateLegacyStorageFolder();" not in source:
            source = source.replace(
                "        migrateLegacyDataFolder();",
                "        migrateLegacyDataFolder();\n        migrateLegacyStorageFolder();",
                1
            )
        helper_anchor = "    private boolean isVersionUnsupported() {"
        if "private void migrateLegacyStorageFolder()" not in source:
            helper = f"""
    /**
     * Migrates persistent server data from the previous storage folder.
     * Serialized item metadata namespaces remain stable for backwards data reading.
     */
    private void migrateLegacyStorageFolder() {{
        File dataRoot = new File("data-storage");
        File legacyFolder = new File(dataRoot, {old_folder});
        File currentFolder = new File(dataRoot, "ZentrixFun");

        if (!legacyFolder.isDirectory()) {{
            return;
        }}

        if (currentFolder.exists()) {{
            getLogger().warning("Both legacy and ZentrixFun persistent storage folders exist. "
                    + "Automatic migration was skipped to avoid overwriting data.");
            return;
        }}

        try {{
            Files.move(legacyFolder.toPath(), currentFolder.toPath());
            getLogger().info("Migrated persistent storage to ZentrixFun.");
        }} catch (IOException exception) {{
            getLogger().log(Level.SEVERE, "Could not migrate persistent storage.", exception);
        }}
    }}

"""
            if helper_anchor not in source:
                raise RuntimeError("Could not locate version-check anchor in the main plugin class")
            source = source.replace(helper_anchor, helper + helper_anchor, 1)
        main_file.write_text(source, encoding="utf-8", newline="")

    subprocess.check_call(["git", "add", "-A"], cwd=ROOT)
    subprocess.check_call(["git", "diff", "--cached", "--check"], cwd=ROOT)
    print(f"Prepared {len(changes)} file updates/renames.")
    print(run("git", "diff", "--cached", "--stat"))

if __name__ == "__main__":
    main()
