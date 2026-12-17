#!/usr/bin/env python3
"""Verify the recovered Axle source/package inventory without game dependencies."""
from __future__ import annotations

import hashlib
from pathlib import Path
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[1]


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def lines(path: Path) -> set[str]:
    return {line.strip() for line in path.read_text(encoding="utf-8").splitlines() if line.strip()}


def main() -> int:
    src_files = {p.stem for p in (ROOT / "src").glob("*.java")}
    prism_src_files = {p.stem for p in (ROOT / "prism-src").glob("*.java")}
    forge_classes = lines(ROOT / "reference" / "forge-class-list.txt")
    prism_classes = lines(ROOT / "reference" / "prism-class-list.txt")

    forge_top_level = {name[:-6] for name in forge_classes if "$" not in name}
    if forge_top_level != src_files:
        missing = sorted(forge_top_level - src_files)
        extra = sorted(src_files - forge_top_level)
        raise RuntimeError(f"Forge source inventory mismatch. Missing={missing}; extra={extra}")

    prism_source_classes = {name[:-6] for name in prism_classes if name in {"pp.class", "nr.class", "amh.class"}}
    if prism_source_classes != prism_src_files:
        missing = sorted(prism_source_classes - prism_src_files)
        extra = sorted(prism_src_files - prism_source_classes)
        raise RuntimeError(f"Prism source inventory mismatch. Missing={missing}; extra={extra}")

    expected_vendor = {
        "ThaumCraftCore.class",
        "eloraam/world/BlockCustomLog.class",
        "ic2/common/BlockRubWood.class",
        "ic2/common/ItemTreetap.class",
        "ic2/common/ItemTreetapElectric.class",
        "thaumcraft/world/BlockCustomWood.class",
    }
    prism_vendor = prism_classes - {"pp.class", "nr.class", "amh.class"}
    if prism_vendor != expected_vendor:
        raise RuntimeError(f"Unexpected third-party Prism overlay set: {sorted(prism_vendor)}")
    sums = {}
    for line in (ROOT / "reference" / "SHA256SUMS.txt").read_text(encoding="utf-8").splitlines():
        line = line.strip()
        if line and not line.startswith("#"):
            digest, rel = line.split(None, 1)
            sums[rel.strip()] = digest
    for rel in expected_vendor:
        path = ROOT / "build-support" / "prism-overlays" / rel
        if not path.is_file() or path.stat().st_size == 0:
            raise RuntimeError(f"Missing pinned Prism overlay: {rel}")
        if sums.get(f"build-support/prism-overlays/{rel}") != sha256(path):
            raise RuntimeError(f"Pinned Prism overlay hash mismatch: {rel}")

    if "CornerStairsDebugOverlay.class" in forge_classes:
        raise RuntimeError("Development-only corner-stair F3 overlay is still in the release inventory")
    debug_state = (ROOT / "src" / "CornerStairsDebugState.java").read_text(encoding="utf-8")
    if "return 0;" not in debug_state or 'return "disabled";' not in debug_state:
        raise RuntimeError("Corner stair diagnostic compatibility holder is not inert")

    target_note = (ROOT / "docs" / "BUILDING.md").read_text(encoding="utf-8")
    if "does not require a particular whole-JAR SHA-256" not in target_note:
        raise RuntimeError("Build documentation does not explain structural target validation")

    reference_forge = ROOT / "reference" / "Axle-1.2.5-Forge-1.0.0-reference.jar"
    reference_prism = ROOT / "reference" / "Axle-1.2.5-Prism-JAR-Mod-1.0.0-reference.zip"
    for ref in (reference_forge, reference_prism):
        if not ref.is_file() or ref.stat().st_size == 0:
            raise RuntimeError(f"Missing tested reference artifact: {ref.name}")
        if sums.get(ref.name) != sha256(ref):
            raise RuntimeError(f"Reference artifact hash mismatch: {ref.name}")
    with zipfile.ZipFile(reference_forge) as archive:
        if {n for n in archive.namelist() if n.endswith(".class")} != forge_classes:
            raise RuntimeError("Reference Forge JAR does not match its recorded class inventory")
        if archive.testzip() is not None:
            raise RuntimeError("Reference Forge JAR has a corrupt member")
    with zipfile.ZipFile(reference_prism) as archive:
        if {n for n in archive.namelist() if n.endswith(".class")} != prism_classes:
            raise RuntimeError("Reference Prism ZIP does not match its recorded class inventory")
        if archive.testzip() is not None:
            raise RuntimeError("Reference Prism ZIP has a corrupt member")

    print(f"PASS: {len(src_files)} Forge Java source units cover {len(forge_classes)} release class files.")
    print(f"PASS: {len(prism_src_files)} Prism Java source units cover the three Axle-owned replacement classes.")
    print(f"PASS: all {len(expected_vendor)} pinned third-party Prism overlays are present.")
    print("PASS: development F3 overlay is absent; diagnostic state methods are inert.")
    print("PASS: reference Forge and Prism packages are valid and match the recorded inventories.")
    print("NOTE: source compilation requires a structurally compatible Minecraft 1.2.5 / Forge 3.4.9.171 target.")
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as exc:
        print(f"FAIL: {exc}", file=sys.stderr)
        raise SystemExit(1)
