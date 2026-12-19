#!/usr/bin/env python3
"""Generates the solid electricity item sprites (one per voltage tier, LV..MAX).

Each sprite is vanilla's stone block texture tinted with the voltage tier's GregTech colour, so
the item reads as a piece of stone and matches the tier's battery berry colour. The output goes
to src/main/resources/assets/cropsnhextra/textures/items/electricSolid<Name>.png, where
ItemElectricSolid looks it up via setTextureName("cropsnhextra:electricSolid<Name>").
"""
import io
import os
import zipfile

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
PROJECT = os.path.dirname(HERE)
OUT = os.path.join(PROJECT, "src", "main", "resources", "assets", "cropsnhextra", "textures", "items")
VERSION_JAR = r"D:\MC\HMCL\.minecraft\versions\GT New Horizons 2.9.2\GT New Horizons 2.9.2.jar"
STONE_ENTRY = "assets/minecraft/textures/blocks/stone.png"

# GT's voltage tier colours (TIER_COLORS) for LV..MAX, matching ExtraCropBaseBatteryBerry.TIER_COLORS.
TIER_COLORS = {
    "LV": (0x00, 0xAA, 0x00),
    "MV": (0xFF, 0xAA, 0x00),
    "HV": (0xFF, 0xFF, 0x55),
    "EV": (0x55, 0x55, 0x55),
    "IV": (0x55, 0x55, 0xFF),
    "LuV": (0xFF, 0x55, 0xFF),
    "ZPM": (0x55, 0xFF, 0xFF),
    "UV": (0x00, 0xAA, 0x00),
    "UHV": (0xAA, 0x00, 0x00),
    "UEV": (0xAA, 0x00, 0xAA),
    "UIV": (0x00, 0x00, 0xAA),
    "UMV": (0xFF, 0x55, 0x55),
    "UXV": (0xAA, 0x00, 0x00),
    "MAX": (0xFF, 0xFF, 0xFF),
}


def tint(stone, rgb):
    """Multiplies each stone pixel by the tier colour, keeping the stone's own shading."""
    r, g, b = rgb
    out = Image.new("RGBA", stone.size)
    src = stone.load()
    dst = out.load()
    for y in range(stone.size[1]):
        for x in range(stone.size[0]):
            pr, pg, pb, pa = src[x, y]
            if pa == 0:
                dst[x, y] = (0, 0, 0, 0)
                continue
            dst[x, y] = (pr * r // 255, pg * g // 255, pb * b // 255, pa)
    return out


def main():
    with zipfile.ZipFile(VERSION_JAR) as jar:
        stone = Image.open(io.BytesIO(jar.read(STONE_ENTRY))).convert("RGBA")
    os.makedirs(OUT, exist_ok=True)
    for tier, rgb in TIER_COLORS.items():
        out = tint(stone, rgb)
        path = os.path.join(OUT, "electricSolid%s.png" % tier)
        out.save(path)
        print("wrote %s" % path)


if __name__ == "__main__":
    main()
