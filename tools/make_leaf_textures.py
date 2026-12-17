"""Generates the material leaf textures for the solid crops this addon adds.

A leaf is what the solid crops harvest into, so it has to read as "the dust of that material".
The base mod already draws leaves for its own ore crops, and the scheelinium leaf is the template
the user pointed at: a 16x16 monochrome sprite, eight shades of one colour, a small stem at the
bottom left. This script reuses that exact sprite's shape and shade ramp and only replaces the
colour: the brightest shade becomes the material's GT dust colour (Materials.mRGBa, i.e. the RGB
half of the ARGB value the material is defined with) and the other seven shades are that colour
scaled down by the same factors the reference sprite uses.

That keeps every leaf in the same family as the base mod's leaves while making it obvious at a
glance which material it belongs to.

The colours below are copied from the GT5U 5.09.54.277 material definitions (the `setARGB` call in
each `load<Material>` method of Materials). A material defined only through `setColor(Dyes)` still
carries an explicit `setARGB`, so there is no dye lookup here. Check them with
`.tmp/extract_matdata.py` if the GT version changes.

Run with the bundled Python (needs Pillow):
    python make_leaf_textures.py
"""

import os

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
REF_LEAF = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "items", "materialLeaf", "scheeliniumLeaf.png",
)
OUT_ITEMS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "items", "materialLeaf")

# Leaf variant id -> GT dust RGB
LEAVES = {
    "chromeLeaf": (255, 230, 230),
    "magnesiumLeaf": (255, 200, 200),
    "grossularLeaf": (200, 100, 0),
    "amethystLeaf": (210, 50, 210),
    "topazLeaf": (255, 128, 0),
    "opalLeaf": (0, 0, 255),
    "jadeLeaf": (0, 100, 0),
    "amberLeaf": (255, 128, 0),
    "blueTopazLeaf": (0, 0, 255),
    "boraxLeaf": (250, 250, 250),
    "cryoliteLeaf": (191, 239, 255),
    "spodumeneLeaf": (190, 170, 170),
    "lepidoliteLeaf": (240, 50, 140),
    "zeoliteLeaf": (240, 230, 230),
    "talcLeaf": (90, 180, 90),

    # --- 0.0.13: the LV~MV bee themed solid crops ---
    # Certus quartz and firestone are the two LV materials; fluix, dark steel and stainless steel are
    # the MV ones. Fluix carries no setARGB in GT5U 5.09.54.277, so it falls back to the builder's
    # default white; the remaining four are the RGB halves of their own setARGB values.
    "certusQuartzLeaf": (210, 210, 230),
    "firestoneLeaf": (200, 20, 0),
    "fluixLeaf": (255, 255, 255),
    "darkSteelLeaf": (80, 70, 80),
    "stainlessSteelLeaf": (200, 200, 220),

    # --- 0.0.14: the HV~IV solid crops ---
    # The RGB halves of each material's setARGB value, or dyeBlack (0x202020) for thorium and
    # bedrockium, which carry no explicit ARGB in GT5U 5.09.54.277.
    "pyrotheumLeaf": (255, 128, 0),
    "cryotheumLeaf": (0, 148, 203),
    "energeticAlloyLeaf": (255, 140, 25),
    "vibrantAlloyLeaf": (149, 224, 17),
    "neodymiumLeaf": (100, 100, 100),
    "uraniumLeaf": (50, 240, 50),
    "plutoniumLeaf": (240, 50, 50),
    "thoriumLeaf": (32, 32, 32),
    "indiumLeaf": (64, 0, 128),
    "sunnariumLeaf": (255, 255, 0),
    "enderiumLeaf": (89, 145, 135),
    "bedrockiumLeaf": (32, 32, 32),
    "naquadahLeaf": (50, 50, 50),
    "quantiumLeaf": (0, 209, 11),

    # --- 0.0.15: the LuV~UEV solid crops ---
    # The RGB halves of each material's setARGB value where it has one. Infinity and infinity catalyst
    # carry no explicit ARGB in GT5U 5.09.54.277 (dyeLightGray), so they are given visible pale tones
    # that read as their names; rare earth and kevlar likewise get their own RGB halves.
    "rareEarthLeaf": (128, 128, 100),
    "europiumLeaf": (246, 181, 255),
    "triniumLeaf": (200, 200, 210),
    "oriharukonLeaf": (103, 125, 104),
    "lutetiumLeaf": (188, 62, 199),
    "americiumLeaf": (200, 200, 200),
    "naquadriaLeaf": (30, 30, 30),
    "neutroniumLeaf": (250, 250, 250),
    "cosmicNeutroniumLeaf": (50, 50, 55),
    "kevlarLeaf": (240, 240, 120),
    "infinityCatalystLeaf": (200, 200, 200),
    "infinityLeaf": (255, 255, 255),
}

TRANSPARENT_INDEX = 0
WHITE_INDEX = 9


def read_template():
    """Return (16x16 index grid, {shade index: RGB}, list of shade indices sorted brightest first)."""
    image = Image.open(REF_LEAF)
    assert image.mode == "P" and image.size == (16, 16), "scheeliniumLeaf.png changed shape"
    palette = image.getpalette()
    pixels = image.load()
    grid = [[pixels[x, y] for x in range(16)] for y in range(16)]

    shades = sorted({pixels[x, y] for y in range(16) for x in range(16)} - {TRANSPARENT_INDEX})
    colors = {index: tuple(palette[3 * index:3 * index + 3]) for index in shades}
    brightest = max(shades, key=lambda index: max(colors[index]))
    return grid, colors, brightest


def build_palette(base, colors, brightest):
    """Scale the material colour by the same factors the reference sprite uses for its shades."""
    peak = max(colors[brightest])
    palette = {index: tuple(round(channel * max(colors[index]) / peak) for channel in base)
               for index in colors}
    return palette


def write_leaf(name, base, grid, colors, brightest):
    palette = build_palette(base, colors, brightest)
    out = Image.new("P", (16, 16), TRANSPARENT_INDEX)
    flat = []
    for index in range(10):
        if index == TRANSPARENT_INDEX:
            flat.extend((0, 0, 0))
        elif index == WHITE_INDEX:
            flat.extend((255, 255, 255))
        else:
            flat.extend(palette[index])
    out.putpalette(flat)
    pixels = out.load()
    for y in range(16):
        for x in range(16):
            pixels[x, y] = grid[y][x]
    out.save(os.path.join(OUT_ITEMS, name + ".png"), transparency=TRANSPARENT_INDEX)
    return palette


def main():
    grid, colors, brightest = read_template()
    os.makedirs(OUT_ITEMS, exist_ok=True)
    for name, base in LEAVES.items():
        palette = write_leaf(name, base, grid, colors, brightest)
        print(f"{name}.png  base={base}  shades={[palette[i] for i in sorted(palette)]}")


if __name__ == "__main__":
    main()
