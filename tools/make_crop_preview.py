"""Builds docs/crop-textures-preview.png out of the crop textures this addon ships.

One row per crop: stage 1 and stage 4 sprites (the mature stage is what identifies the crop),
read from the shipped files under src/main/resources so the sheet shows what ends up in the jar.
Labels use the crop ids in English; Pillow's bitmap font has no CJK coverage.

Run with the bundled Python (needs Pillow):
    python make_crop_preview.py
"""

import os

from PIL import Image, ImageDraw

HERE = os.path.dirname(os.path.abspath(__file__))
CROPS = os.path.join(
    HERE, "..", "src", "main", "resources", "assets", "cropsnhextra", "textures", "blocks", "crops")
OUT = os.path.join(HERE, "..", "docs", "crop-textures-preview.png")

SCALE = 2
CELL = 16 * SCALE
PAD = 4
LABEL_W = 150
ROW_H = CELL + PAD
HEADER_H = 20
COLS = 3
BACKGROUND = (30, 30, 34, 255)
LABEL_COLOUR = (198, 198, 206, 255)


def main():
    ids = sorted(
        d for d in os.listdir(CROPS)
        if os.path.isdir(os.path.join(CROPS, d))
        and os.path.exists(os.path.join(CROPS, d, "4.png")))
    rows = (len(ids) + COLS - 1) // COLS
    cell_w = LABEL_W + 2 * (CELL + PAD) + PAD
    width = COLS * cell_w + PAD
    height = HEADER_H + rows * ROW_H + PAD
    sheet = Image.new("RGBA", (width, height), BACKGROUND)
    draw = ImageDraw.Draw(sheet)

    for col in range(COLS):
        x = PAD + col * cell_w
        draw.text((x + LABEL_W + PAD, 5), "stage 1 / stage 4", fill=LABEL_COLOUR)

    for index, crop in enumerate(ids):
        col = index // rows
        row = index % rows
        x0 = PAD + col * cell_w
        y = HEADER_H + row * ROW_H
        draw.text((x0, y + CELL // 2 - 4), crop, fill=LABEL_COLOUR)
        for j, stage in enumerate((1, 4)):
            path = os.path.join(CROPS, crop, "%d.png" % stage)
            if not os.path.exists(path):
                continue
            sprite = Image.open(path).convert("RGBA")
            if sprite.size != (16, 16):
                raise SystemExit("%s is %dx%d, expected 16x16" % (path, *sprite.size))
            sheet.alpha_composite(
                sprite.resize((CELL, CELL), Image.NEAREST),
                (x0 + LABEL_W + PAD + j * (CELL + PAD), y))

    sheet.save(OUT)
    print("wrote %s  %dx%d  %d crops" % (os.path.relpath(OUT, HERE), width, height, len(ids)))


if __name__ == "__main__":
    main()
