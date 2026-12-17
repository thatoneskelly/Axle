#!/usr/bin/env python3
"""Compile Axle 1.1.0 for a structurally verified Minecraft 1.2.5 / Forge 3.4.9.171 target."""
from __future__ import annotations

import argparse
import hashlib
import os
from pathlib import Path
import shutil
import subprocess
import sys
import tempfile
import zipfile

ROOT = Path(__file__).resolve().parents[1]
VERSION = "1.1.0"
FORGE_NAME = f"Axle-1.2.5-Forge-{VERSION}.jar"
PRISM_NAME = f"Axle-1.2.5-Prism-JAR-Mod-{VERSION}.zip"
FORGE_CLASS_LIST = ROOT / "reference" / "forge-class-list.txt"
PRISM_CLASS_LIST = ROOT / "reference" / "prism-class-list.txt"
REFERENCE_FORGE = ROOT / "reference" / "Axle-1.2.5-Forge-1.0.0-reference.jar"
REFERENCE_PRISM = ROOT / "reference" / "Axle-1.2.5-Prism-JAR-Mod-1.0.0-reference.zip"

VENDOR_OVERLAYS = (
    "ThaumCraftCore.class",
    "eloraam/world/BlockCustomLog.class",
    "ic2/common/BlockRubWood.class",
    "ic2/common/ItemTreetap.class",
    "ic2/common/ItemTreetapElectric.class",
    "thaumcraft/world/BlockCustomWood.class",
)
REQUIRED_TARGET_CLASSES = (
    "BaseMod.class",
    "ModLoader.class",
    "pb.class",
    "yr.class",
    "ali.class",
    "vl.class",
    "cpw/mods/fml/common/Loader.class",
    "cpw/mods/fml/common/ModContainer.class",
    "forge/MinecraftForgeClient.class",
)
NEI_CLASS = "codechicken/nei/IConfigureNEI.class"


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def run(args: list[str], cwd: Path = ROOT) -> str:
    result = subprocess.run(args, cwd=cwd, text=True, stdout=subprocess.PIPE,
                            stderr=subprocess.STDOUT, check=False)
    if result.returncode:
        raise RuntimeError(f"Command failed ({result.returncode}): {' '.join(args)}\n{result.stdout}")
    return result.stdout


def find_tool(name: str) -> str:
    found = shutil.which(name)
    if found:
        return found
    suffix = ".exe" if os.name == "nt" else ""
    home = os.environ.get("JAVA_HOME")
    if home:
        candidate = Path(home) / "bin" / (name + suffix)
        if candidate.is_file():
            return str(candidate)
    raise RuntimeError(f"Required JDK tool not found on PATH/JAVA_HOME: {name}")


def read_class_list(path: Path) -> list[str]:
    return sorted(line.strip() for line in path.read_text(encoding="utf-8").splitlines() if line.strip())


def class_major(data: bytes) -> int:
    if data[:4] != b"\xca\xfe\xba\xbe":
        raise RuntimeError("Invalid Java class file (bad CAFEBABE header)")
    return int.from_bytes(data[6:8], "big")


def verify_pinned_overlays() -> None:
    sums_path = ROOT / "reference" / "SHA256SUMS.txt"
    expected = {}
    for line in sums_path.read_text(encoding="utf-8").splitlines():
        line = line.strip()
        if not line or line.startswith("#"):
            continue
        digest, rel = line.split(None, 1)
        expected[rel.strip()] = digest
    for name in VENDOR_OVERLAYS:
        rel = f"build-support/prism-overlays/{name}"
        path = ROOT / rel
        if not path.is_file():
            raise RuntimeError(f"Pinned third-party Prism overlay is missing: {rel}")
        actual = sha256_file(path)
        if expected.get(rel) != actual:
            raise RuntimeError(f"Pinned Prism overlay hash mismatch: {rel}")


def verify_target(target: Path, nei_api: Path | None) -> str:
    """Check the expected legacy runtime structure, not a particular modpack fingerprint."""
    digest = sha256_file(target)
    try:
        with zipfile.ZipFile(target) as archive:
            names = set(archive.namelist())
    except zipfile.BadZipFile as exc:
        raise RuntimeError(f"Target is not a readable JAR/ZIP archive: {target}") from exc
    missing = [name for name in REQUIRED_TARGET_CLASSES if name not in names]
    if missing:
        raise RuntimeError(
            "Target does not have the required Minecraft 1.2.5 / Forge 3.4.9.171 structure; "
            "missing classes: " + ", ".join(missing)
        )
    has_nei = NEI_CLASS in names
    if not has_nei and (nei_api is None or not nei_api.is_file()):
        raise RuntimeError(
            "NEI 1.3.0.1 API is not present in the target JAR. Supply --nei-api-jar with the actual NEI client/API archive."
        )
    return digest


def classpath_join(paths: list[Path]) -> str:
    return os.pathsep.join(str(path) for path in paths)


def javap_surface(javap: str, classpath: Path, binary_name: str) -> tuple[str, ...]:
    output = run([javap, "-classpath", str(classpath), "-p", "-s", binary_name])
    # javap member order and compiler-generated access bridges are not source ABI.
    # Compare the remaining declaration/descriptor pairs as a sorted set.
    lines = [line.strip() for line in output.splitlines()]
    members: list[str] = []
    pending: str | None = None
    for line in lines:
        if not line or line.startswith(("Compiled from ", "public class ", "public final class ",
                                        "class ", "final class ", "interface ", "public interface ")):
            continue
        if line.startswith("descriptor: "):
            if pending is not None:
                descriptor = line[len("descriptor: "):]
                if "CornerStairsDebugState$1" not in descriptor and "access$" not in pending:
                    members.append(pending + " " + descriptor)
            pending = None
        elif line.endswith(";") or ("(" in line and ")" in line):
            pending = line
    return tuple(sorted(members))


def verify_signatures(javap: str, candidate: Path, reference: Path, class_names: list[str]) -> None:
    failures = []
    for entry in class_names:
        binary_name = entry[:-6].replace("/", ".")
        actual = javap_surface(javap, candidate, binary_name)
        expected = javap_surface(javap, reference, binary_name)
        if actual != expected:
            failures.append(binary_name)
    if failures:
        raise RuntimeError(
            "The recovered sources do not reproduce the reference class signatures for: "
            + ", ".join(failures)
            + ". Review the CFR output before distributing this rebuilt binary."
        )


def verify_nei_damage_variant_dispatch(javap: str, classpath: Path) -> None:
    """Reject the raw ArrayList overload, which expects int[] ranges rather than Integer values."""
    output = run([javap, "-classpath", str(classpath), "-c", "-p", "NEIAxleConfig"])
    expected = "codechicken/nei/API.setItemDamageVariants:(ILjava/util/Collection;)V"
    wrong = "codechicken/nei/API.setItemDamageVariants:(ILjava/util/ArrayList;)V"
    if output.count(expected) != 3 or wrong in output:
        raise RuntimeError(
            "NEIAxleConfig must route all three integer damage-variant registrations through "
            "NEI's Collection overload; the ArrayList overload stores int[] ranges directly."
        )


def write_zip(path: Path, files: dict[str, bytes], text_files: dict[str, str] | None = None) -> None:
    with zipfile.ZipFile(path, "w", compression=zipfile.ZIP_DEFLATED, compresslevel=9) as archive:
        for arcname, data in sorted(files.items()):
            archive.writestr(arcname, data)
        for arcname, content in sorted((text_files or {}).items()):
            archive.writestr(arcname, content)
    with zipfile.ZipFile(path) as archive:
        bad = archive.testzip()
        if bad:
            raise RuntimeError(f"Corrupt archive member {bad} in {path.name}")


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--target-jar", type=Path, required=True,
                        help="Exact merged Minecraft 1.2.5 / Forge target JAR used for the tested release")
    parser.add_argument("--nei-api-jar", type=Path, default=None,
                        help="NEI 1.3.0.1 API/client JAR, only needed when it is absent from --target-jar")
    parser.add_argument("--extra-classpath", type=Path, action="append", default=[],
                        help="Additional compile-time JAR/directory; may be supplied more than once")
    parser.add_argument("--output-dir", type=Path, default=ROOT / "release")
    args = parser.parse_args()

    target = args.target_jar.expanduser().resolve()
    nei_api = args.nei_api_jar.expanduser().resolve() if args.nei_api_jar else None
    if not target.is_file():
        raise RuntimeError(f"Target JAR does not exist: {target}")
    if nei_api is not None and not nei_api.is_file():
        raise RuntimeError(f"NEI API JAR does not exist: {nei_api}")
    extra = [p.expanduser().resolve() for p in args.extra_classpath]
    for path in extra:
        if not path.exists():
            raise RuntimeError(f"Additional classpath entry does not exist: {path}")

    verify_pinned_overlays()
    target_hash = verify_target(target, nei_api)
    javac, javap = find_tool("javac"), find_tool("javap")
    output = args.output_dir.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=True)

    forge_classes = read_class_list(FORGE_CLASS_LIST)
    prism_classes = read_class_list(PRISM_CLASS_LIST)
    source_files = sorted((ROOT / "src").glob("*.java")) + sorted((ROOT / "prism-src").glob("*.java"))
    if len(source_files) != 48:
        raise RuntimeError(f"Expected 48 recovered Java source units (45 Forge + 3 Prism), found {len(source_files)}")

    with tempfile.TemporaryDirectory(prefix="axle-1.1.0-build-") as temp_name:
        temp = Path(temp_name)
        classes = temp / "classes"
        classes.mkdir()
        compile_paths = [target]
        if nei_api is not None:
            compile_paths.append(nei_api)
        compile_paths.extend(extra)
        compile_cp = classpath_join(compile_paths)
        run([javac, "-source", "8", "-target", "8", "-Xlint:-options",
             "-classpath", compile_cp, "-d", str(classes), *map(str, source_files)])
        verify_nei_damage_variant_dispatch(javap, Path(classpath_join([classes, *compile_paths])))

        forge_files: dict[str, bytes] = {}
        for name in forge_classes:
            path = classes / name
            if not path.is_file():
                raise RuntimeError(f"Compiled Forge class is missing: {name}")
            data = path.read_bytes()
            if class_major(data) != 52:
                raise RuntimeError(f"Forge class is not Java 8 bytecode: {name} (major {class_major(data)})")
            forge_files[name] = data

        prism_files: dict[str, bytes] = {}
        source_prism = {"pp.class", "nr.class", "amh.class"}
        for name in prism_classes:
            if name in source_prism:
                path = classes / name
                if not path.is_file():
                    raise RuntimeError(f"Compiled Prism source class is missing: {name}")
                data = path.read_bytes()
                if class_major(data) != 52:
                    raise RuntimeError(f"Prism replacement class is not Java 8 bytecode: {name}")
                prism_files[name] = data
            else:
                path = ROOT / "build-support" / "prism-overlays" / name
                if not path.is_file():
                    raise RuntimeError(f"Pinned third-party Prism overlay is missing: {name}")
                prism_files[name] = path.read_bytes()

        forge_manifest = (
            f"Manifest-Version: 1.0\r\n"
            "Implementation-Title: Axle - Minecraft 1.2.5\r\n"
            f"Implementation-Version: {VERSION}\r\n"
            "FML-Mod-Type: ModLoader\r\n\r\n"
        )
        forge_marker = (
            f"Minecraft 1.2.5 Axle Forge release {VERSION}\n"
            f"Target Minecraft 1.2.5 / Forge 3.4.9.171 JAR SHA-256: {target_hash}\n"
            "Compatibility patch based on the Axle 1.0.0 release baseline.\n"
            "The F3 corner-stair diagnostic overlay is not registered or included.\n"
            "All gameplay, block/item IDs, metadata, recipes, rendering, drops and optional compatibility implementations are retained.\n"
        )
        prism_marker = (
            f"Minecraft 1.2.5 Axle Prism JAR Mod patch {VERSION}\n"
            f"Target Minecraft 1.2.5 / Forge 3.4.9.171 JAR SHA-256: {target_hash}\n"
            "Compatibility patch based on the Axle 1.0.0 Prism baseline.\n"
            "All nine Prism replacement/compatibility classes are retained, including six pinned third-party overlays.\n"
            "Six third-party overlay class files are pinned build inputs under build-support/prism-overlays/.\n"
            "The F3 corner-stair diagnostic overlay is not part of this release.\n"
        )

        forge_path = output / FORGE_NAME
        prism_path = output / PRISM_NAME
        write_zip(forge_path, forge_files,
                  {"META-INF/MANIFEST.MF": forge_manifest,
                   "META-INF/Axle-Forge-1.1.0.txt": forge_marker})
        write_zip(prism_path, prism_files,
                  {"META-INF/Axle-Prism-1.1.0.txt": prism_marker})

        # Compare every Axle Forge type's declared fields/methods/descriptors with the tested release.
        verify_signatures(javap, forge_path, REFERENCE_FORGE, forge_classes)
        # Compare the three source-rebuilt vanilla replacements against the tested Prism binary surface.
        with tempfile.TemporaryDirectory(prefix="axle-prism-ref-") as ref_name:
            ref_jar = Path(ref_name) / "reference-prism.jar"
            shutil.copy2(REFERENCE_PRISM, ref_jar)
            verify_signatures(javap, prism_path, ref_jar, ["pp.class", "nr.class", "amh.class"])

        # Re-check the packaged inventories and archives after write.
        with zipfile.ZipFile(forge_path) as archive:
            if sorted(n for n in archive.namelist() if n.endswith(".class")) != forge_classes:
                raise RuntimeError("Forge package class inventory differs from the tested release")
            if archive.testzip() is not None:
                raise RuntimeError("Forge JAR integrity check failed")
        with zipfile.ZipFile(prism_path) as archive:
            if sorted(n for n in archive.namelist() if n.endswith(".class")) != prism_classes:
                raise RuntimeError("Prism package class inventory differs from the tested release")
            if archive.testzip() is not None:
                raise RuntimeError("Prism ZIP integrity check failed")

    print(f"Built {forge_path}")
    print(f"Built {prism_path}")
    print("PASS: target structure, Java 8 bytecode, class inventories, ABI signatures and archive integrity.")
    print("Run the in-game regression checklist in docs/TESTING.md before distributing rebuilt binaries.")
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as exc:
        print(f"BUILD FAILED: {exc}", file=sys.stderr)
        raise SystemExit(1)
