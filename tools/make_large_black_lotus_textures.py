"""Generates the textures for the large black lotus crop.

The item icon is the vanilla waterlily texture (16x16 grayscale) recoloured to Botania's black lotus
palette: the four grey shades of waterlily.png are mapped onto the dark indigo ramp of Botania's
blackLotus.png, so the item reads as the black lotus while keeping the vanilla waterlily silhouette.

The crop stage sprites are the base mod's waterLily stages 1..3 with the flower pixels (blue and
light grey) recoloured to the same dark indigo ramp; the green lily pad pixels are kept untouched so
the plant still sits naturally on the pad.

Run with the bundled Python (needs Pillow):
    python make_large_black_lotus_textures.py
"""

import io
import os
import zipfile

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
REF_CROPS = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "blocks", "crops",
)
OUT_CROPS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "blocks", "crops", "largeBlackLotus")
OUT_ITEM = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                        "textures", "items", "largeBlackLotus.png")

VERSION_JAR = r"D:\MC\HMCL\.minecraft\versions\GT New Horizons 2.9.2\GT New Horizons 2.9.2.jar"
VANILLA_WATERLILY = "assets/minecraft/textures/blocks/waterlily.png"

# Botania blackLotus.png palette anchors, darkest to brightest.
ITEM_SHADES = {
    86: (11, 11, 20),
    104: (13, 14, 25),
    127: (17, 18, 31),
    150: (21, 22, 38),
}

# Ramp for the flower pixels of the crop stage sprites (luminance 0 -> 255).
FLOWER_DARK = (6, 6, 12)
FLOWER_LIGHT = (21, 22, 38)


def pixels_of(img):
    return list(img.convert("RGBA").getdata())


def save_indexed(img, path):
    pixels = pixels_of(img)
    palette = [(0, 0, 0)]
    lookup = {}
    indices = []
    for r, g, b, a in pixels:
        if a == 0:
            indices.append(0)
            continue
        key = (r, g, b)
        if key not in lookup:
            lookup[key] = len(palette)
            palette.append(key)
        indices.append(lookup[key])

    out = Image.new("P", img.size)
    out.putpalette([channel for colour in palette for channel in colour])
    out.putdata(indices)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    out.save(path, optimize=True, transparency=0)


def item_shade(gray):
    shades = sorted(ITEM_SHADES)
    if gray <= shades[0]:
        return ITEM_SHADES[shades[0]]
    if gray >= shades[-1]:
        return ITEM_SHADES[shades[-1]]
    for lo, hi in zip(shades, shades[1:]):
        if lo <= gray <= hi:
            t = (gray - lo) / float(hi - lo)
            a, b = ITEM_SHADES[lo], ITEM_SHADES[hi]
            return tuple(int(round(a[i] + (b[i] - a[i]) * t)) for i in range(3))
    return ITEM_SHADES[shades[-1]]


def flower_shade(r, g, b):
    lum = 0.299 * r + 0.587 * g + 0.114 * b
    t = lum / 255.0
    return tuple(int(round(FLOWER_DARK[i] + (FLOWER_LIGHT[i] - FLOWER_DARK[i]) * t)) for i in range(3))


def is_pad(r, g, b):
    return g > r and g > b


def write_item():
    with zipfile.ZipFile(VERSION_JAR) as jar:
        data = jar.read(VANILLA_WATERLILY)
    img = Image.open(io.BytesIO(data)).convert("RGBA")
    if img.size != (16, 16):
        raise SystemExit("vanilla waterlily is %s, expected 16x16" % (img.size,))

    out = Image.new("RGBA", (16, 16))
    result = []
    for r, g, b, a in pixels_of(img):
        if a == 0:
            result.append((0, 0, 0, 0))
        else:
            nr, ng, nb = item_shade(int(round(0.299 * r + 0.587 * g + 0.114 * b)))
            result.append((nr, ng, nb, 255))
    out.putdata(result)
    save_indexed(out, OUT_ITEM)
    print("wrote %s" % OUT_ITEM)


def write_stages():
    for stage in (1, 2, 3):
        src = os.path.join(REF_CROPS, "waterLily", "%d.png" % stage)
        img = Image.open(src).convert("RGBA")
        if img.size != (16, 16):
            raise SystemExit("%s is %s, expected 16x16" % (src, img.size))

        out = Image.new("RGBA", (16, 16))
        result = []
        kept = 0
        changed = 0
        for r, g, b, a in pixels_of(img):
            if a == 0:
                result.append((0, 0, 0, 0))
            elif is_pad(r, g, b):
                result.append((r, g, b, a))
                kept += 1
            else:
                nr, ng, nb = flower_shade(r, g, b)
                result.append((nr, ng, nb, 255))
                changed += 1
        out.putdata(result)
        dst = os.path.join(OUT_CROPS, "%d.png" % stage)
        save_indexed(out, dst)
        print("wrote %s (pad kept %d, flower recoloured %d)" % (dst, kept, changed))


def main():
    write_item()
    write_stages()


if __name__ == "__main__":
    main()
