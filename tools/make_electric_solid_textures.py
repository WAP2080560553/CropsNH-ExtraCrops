#!/usr/bin/env python3
"""Generates the solid electricity item sprites (one per voltage tier, LV..IV).

Each sprite is an isometric stone block (top, left and right faces of vanilla's stone texture,
shaded like the vanilla block item render) tinted with the voltage tier's GregTech colour, so the
item reads as a stone cube and matches the tier's battery berry colour. The output goes to
src/main/resources/assets/cropsnhextra/textures/items/electricSolid<Name>.png, where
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

# GT's voltage tier colours (TIER_COLORS) for LV..IV, matching ExtraCropBaseBatteryBerry.TIER_COLORS.
TIER_COLORS = {
    "LV": (0x00, 0xAA, 0x00),
    "MV": (0xFF, 0xAA, 0x00),
    "HV": (0xFF, 0xFF, 0x55),
    "EV": (0x55, 0x55, 0x55),
    "IV": (0x55, 0x55, 0xFF),
}

SIZE = 16
# Isometric cube projection: a unit step along x/y moves (7, 4) on screen and a unit step up
# moves (0, -8), so the cube fills the 16x16 sprite (top vertex (8,0), bottom vertex (8,16)).
HALF_W = 7.0
HALF_H = 4.0
EDGE_H = 8.0
# Face shading measured from the vanilla stone block item render: top 1.0, left face ~0.65,
# right face ~0.43.
SHADE_TOP = 1.0
SHADE_LEFT = 0.65
SHADE_RIGHT = 0.43


def sample(src, u, v):
    x = min(15, max(0, int(u * 16)))
    y = min(15, max(0, int(v * 16)))
    return src[x, y]


def render_cube(stone, rgb):
    out = Image.new("RGBA", (SIZE, SIZE))
    dst = out.load()
    src = stone.load()
    r, g, b = rgb
    for iy in range(SIZE):
        for ix in range(SIZE):
            px = ix + 0.5
            py = iy + 0.5
            dx = (px - 8.0) / HALF_W
            dy = py / HALF_H

            # Top face (z = 1).
            u = (dx + dy) / 2.0
            v = (dy - dx) / 2.0
            if 0.0 <= u <= 1.0 and 0.0 <= v <= 1.0:
                pr, pg, pb, _ = sample(src, u, v)
                shade = SHADE_TOP
            else:
                # Left face (y = 1).
                u = dx + 1.0
                w = (EDGE_H + HALF_H * (u + 1.0) - py) / EDGE_H
                if 0.0 <= u <= 1.0 and 0.0 <= w <= 1.0:
                    pr, pg, pb, _ = sample(src, u, 1.0 - w)
                    shade = SHADE_LEFT
                else:
                    # Right face (x = 1).
                    v = 1.0 - dx
                    w = (EDGE_H + HALF_H * (1.0 + v) - py) / EDGE_H
                    if 0.0 <= v <= 1.0 and 0.0 <= w <= 1.0:
                        pr, pg, pb, _ = sample(src, v, 1.0 - w)
                        shade = SHADE_RIGHT
                    else:
                        continue
            dst[ix, iy] = (
                int(pr * shade * r / 255.0),
                int(pg * shade * g / 255.0),
                int(pb * shade * b / 255.0),
                255,
            )
    return out


def main():
    with zipfile.ZipFile(VERSION_JAR) as jar:
        stone = Image.open(io.BytesIO(jar.read(STONE_ENTRY))).convert("RGBA")
    os.makedirs(OUT, exist_ok=True)
    for tier, rgb in TIER_COLORS.items():
        out = render_cube(stone, rgb)
        path = os.path.join(OUT, "electricSolid%s.png" % tier)
        out.save(path)
        print("wrote %s" % path)


if __name__ == "__main__":
    main()

