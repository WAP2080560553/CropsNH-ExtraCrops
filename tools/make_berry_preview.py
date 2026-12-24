"""Builds docs/berry-textures-preview.png out of the textures this addon ships.

This is a documentation script, not a texture script: it reads the PNGs that
make_berry_textures.py already wrote into src/main/resources and lays them out as one row per
berry (four growth stages, then the item sprite) so a reviewer can check the set at a glance
without unpacking the jar.

It reads the shipped files rather than re-running the colour transform on purpose. A preview
built from the same code path as the assets can only prove the code is self-consistent; a
preview built from the files proves what actually ends up in the jar.

Labels are drawn in English with Pillow's built-in bitmap font, which has no CJK coverage, so
the ids are used verbatim instead of the display names from the lang files.

Run with the bundled Python (needs Pillow):
    python make_berry_preview.py
"""

import os

from PIL import Image, ImageDraw

HERE = os.path.dirname(os.path.abspath(__file__))
RES = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra", "textures")
CROPS = os.path.join(RES, "blocks", "crops")
ITEMS = os.path.join(RES, "items", "materialLeaf")
CUSTOM_ITEMS = os.path.join(RES, "items")
OUT = os.path.join(HERE, "..", "docs", "berry-textures-preview.png")

# Same order as ExtraMaterialLeafVariants, so the sheet and the meta ids line up.
BERRIES = [
    "oxygenBerry",
    "hydrogenBerry",
    "chlorineBerry",
    "naturalGasBerry",
    "benzeneBerry",
    "nitrogenBerry",
    "heliumBerry",
    "argonBerry",
    "radonBerry",
    "neonBerry",
    "kryptonBerry",
    "xenonBerry",
    "oganessonBerry",
    "lightFuelBerry",
    "heavyFuelBerry",
    "dieselBerry",
    "nitricAcidBerry",
    "aceticAcidBerry",
    "hydricSulfideBerry",
    "sulfuricAcidBerry",
    "ethenoneBerry",
    "tetranitromethaneBerry",
    "highCetaneDieselBerry",
    "highOctaneGasolineBerry",
    "combustionPromoterBerry",
    "honeyBerry",
    "lvBatteryBerry",
    "mvBatteryBerry",
    "hvBatteryBerry",
    "evBatteryBerry",
    "ivBatteryBerry",
    "luvBatteryBerry",
    "zpmBatteryBerry",
    "uvBatteryBerry",
    "uhvBatteryBerry",
    "uevBatteryBerry",
    "uivBatteryBerry",
    "umvBatteryBerry",
    "uxvBatteryBerry",
    "maxBatteryBerry",
    "bloodBerry",
    "lpBerry",
]

STAGES = (1, 2, 3, 4)

SCALE = 4
CELL = 16 * SCALE
PAD = 6
LABEL_W = 132
ROW_H = CELL + PAD
HEADER_H = 22
BACKGROUND = (30, 30, 34, 255)
LABEL_COLOUR = (198, 198, 206, 255)


def main():
    columns = len(STAGES) + 1
    width = LABEL_W + columns * (CELL + PAD) + PAD
    height = HEADER_H + len(BERRIES) * ROW_H + PAD

    sheet = Image.new("RGBA", (width, height), BACKGROUND)
    draw = ImageDraw.Draw(sheet)

    for index, stage in enumerate(STAGES):
        x = LABEL_W + PAD + index * (CELL + PAD)
        draw.text((x, 6), "stage %d" % stage, fill=LABEL_COLOUR)
    item_x = LABEL_W + PAD + len(STAGES) * (CELL + PAD)
    draw.text((item_x, 6), "item", fill=LABEL_COLOUR)

    for row, berry in enumerate(BERRIES):
        y = HEADER_H + row * ROW_H
        draw.text((PAD, y + CELL // 2 - 4), berry, fill=LABEL_COLOUR)

        sprites = []
        for stage in STAGES:
            path = os.path.join(CROPS, berry, "%d.png" % stage)
            sprites.append((path, Image.open(path).convert("RGBA")))
        item_path = os.path.join(ITEMS, "%s.png" % berry)
        if not os.path.exists(item_path):
            item_path = os.path.join(CUSTOM_ITEMS, "%s.png" % berry)
        sprites.append((item_path, Image.open(item_path).convert("RGBA")))

        for column, (path, sprite) in enumerate(sprites):
            if sprite.size != (16, 16):
                raise SystemExit("%s is %dx%d, expected 16x16" % (path, *sprite.size))
            x = LABEL_W + PAD + column * (CELL + PAD)
            sheet.alpha_composite(sprite.resize((CELL, CELL), Image.NEAREST), (x, y))

    sheet.save(OUT)
    print("wrote %s  %dx%d  %d berries" % (os.path.relpath(OUT, HERE), width, height, len(BERRIES)))


if __name__ == "__main__":
    main()
