"""Generates the growth stage textures for the crops this addon adds.

The base mod ships one directory of four 16x16 PNGs per crop, one per growth stage, and its own
notes on making new ones say to copy an existing folder and colourise every stage the same way.
That is what this does: it takes a donor crop's stages, keeps the green foliage untouched, and
re-hues everything else to the target colour. Foliage is shared across all crops in the base mod,
so leaving it alone is what keeps the new plants looking like they belong to the same set.

The one departure from "copy one folder fifteen times" is that every crop gets its own donor.
Silhouette is what a player actually reads in a field of crops, so fifteen crops sharing two
donors would have looked like two crops in eight colours. See the CROPS table for the details,
including the two green gems that also re-hue their foliage.

Run with the bundled Python (needs Pillow):
    python make_textures.py
"""

import colorsys
import os

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
REF = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "blocks", "crops",
)
OUT = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                   "textures", "blocks", "crops")

# Hue window that counts as foliage. Anything inside is left exactly as it is.
FOLIAGE_MIN = 70.0
FOLIAGE_MAX = 170.0

# id -> (donor, target hue, saturation multiplier, value multiplier, foliage hue or None)
#
# Two things matter when picking a donor.
#
# First, the silhouette. Every crop in the base mod is drawn with a different one, and a player
# reading a field of crops identifies them by shape first and colour second. An earlier version of
# this table gave all seven gems the Rubyne silhouette and all eight minerals the Ferrofern one,
# which made each group look like one crop at a glance. Every entry below therefore uses a
# different donor: fifteen crops, fifteen donors, fifteen silhouettes.
#
# Second, the accent colour has to sit *outside* the foliage window, or the re-hue below leaves it
# untouched and the crop comes out identical to its donor. Olivia is not usable for that reason:
# its gem is olivine, i.e. green, so it would be indistinguishable from every green donor.
#
# The target hue is the hue of the crop's own seed colours in the Java sources, so the seed icon
# and the plant agree. The two genuinely green crops (jade, grossular) also pass a foliage hue:
# their accent is green, which the window would otherwise skip, so both the leaves and the accent
# are shifted into the crop's own green. That keeps them green - as jade and grossular garnet are -
# while still telling them apart from the donor and from each other.
#
# The pale minerals (borax, cryolite, talc, zeolite) are low saturation on purpose: they are white
# or nearly white in reality, so they are separated by silhouette rather than by colour. Magnesium
# is a silver metal and is desaturated entirely.
CROPS = {
    # gems
    #
    # The donor shapes are picked to match the gem: crystal spires for the crystals, berries for
    # amber, flowers for the softer stones.
    "amethyst":   ("rubyne",      274.0, 1.00, 1.05, None),
    "topaz":      ("thiosulfine",  43.0, 1.05, 1.10, None),
    "opal":       ("plumbilia",   200.0, 0.30, 1.45, None),
    "jade":       ("micadia",     130.0, 1.20, 1.05, 112.0),
    "amber":      ("garnydinia",   32.0, 1.10, 1.05, None),
    "blueTopaz":  ("sapphirum",   220.0, 1.00, 1.05, None),
    "grossular":  ("diareed",     105.0, 1.30, 1.10, 96.0),
    # industrial minerals
    "borax":      ("iridine",      45.0, 0.55, 1.30, None),
    "cryolite":   ("tine",        202.0, 0.70, 1.30, None),
    "spodumene":  ("bauxia",      270.0, 1.40, 1.10, None),
    "lepidolite": ("osmianth",    320.0, 1.30, 1.10, None),
    "zeolite":    ("ferrofern",   150.0, 0.40, 1.35, None),
    "talc":       ("withereed",   120.0, 0.25, 1.40, None),
    # metals
    "chrome":     ("nickelback",  200.0, 1.30, 1.15, None),
    "magnesium":  ("stargatium",  200.0, 0.15, 1.25, None),

    # 0.0.13: the fourteen non-berry bee crops that shipped without stage textures. Donors are chosen so
    # each silhouette is unique across both versions.
    "beeswax":         ("dayflower",      45.0, 0.85, 1.10, None),
    "royalJelly":      ("orangeTulip",    48.0, 0.95, 1.15, None),
    "pollen":          ("dandelion",      52.0, 0.95, 1.15, None),
    "propolis":        ("primordialBerry", 22.0, 0.70, 0.95, None),
    "silk":            ("oxeyeDaisy",      0.0, 0.05, 1.15, None),
    "rubber":          ("spidernip",      30.0, 0.30, 0.70, None),
    "certusQuartz":    ("tearstalks",    230.0, 0.55, 1.15, None),
    "firestone":       ("emberMoss",       5.0, 0.95, 1.10, None),
    "fluix":           ("indigo",        250.0, 0.85, 1.05, None),
    "darkSteel":       ("corium",        280.0, 0.35, 0.65, None),
    "stainlessSteel":  ("platina",       210.0, 0.25, 1.10, None),
    "thaumicShards":   ("gaiaWart",      285.0, 0.75, 1.05, None),
    "salisMundus":     ("inkbloom",      290.0, 0.60, 1.15, None),
    "enchantingDrops": ("plumbshade",    320.0, 0.85, 1.15, None),

    # 0.0.14: the fifteen new HV~IV crops.
    "pyrotheum":       ("blazereed",      28.0, 0.95, 1.15, None),
    "cryotheum":       ("azureBluet",    195.0, 0.75, 1.15, None),
    "energeticAlloy":  ("reactoria",      35.0, 0.95, 1.15, None),
    "vibrantAlloy":    ("silviscus",      95.0, 0.95, 1.10, None),
    "neodymium":       ("malaxia",         0.0, 0.00, 0.90, None),
    "uranium":         ("pyrolusium",    120.0, 0.85, 1.05, None),
    "plutonium":       ("galvania",        0.0, 0.80, 1.00, None),
    "thorium":         ("steeleafranks",   0.0, 0.00, 0.75, None),
    "indium":          ("glintWeed",     270.0, 0.85, 0.95, None),
    "lapotron":        ("blueOrchid",    220.0, 0.90, 1.15, None),
    "sunnarium":       ("lemon",          55.0, 1.00, 1.15, None),
    "enderium":        ("enderbloom",    175.0, 0.50, 1.00, None),
    "bedrockium":      ("necrobloom",      0.0, 0.00, 0.65, None),
    "naquadah":        ("magicalNightshade", 0.0, 0.00, 0.60, None),
    "quantium":        ("glowingCoral",  130.0, 1.00, 1.05, None),

    # 0.0.15: the twelve LuV~UEV solid crops (the dragon blood berry is a berry and gets its stages from
    # make_berry_textures.py). Donors are again unique across all versions.
    "rareEarth":       ("argentia",       60.0, 0.45, 1.05, None),
    "europium":        ("glowheat",      293.0, 0.55, 1.15, None),
    "trinium":         ("spaceFlower",   240.0, 0.25, 1.10, None),
    "oriharukon":      ("meatrose",      123.0, 0.35, 0.95, 115.0),
    "lutetium":        ("canola",        292.0, 0.55, 1.15, None),
    "americium":       ("slimeplant",      0.0, 0.00, 0.95, None),
    "naquadria":       ("milkWart",        0.0, 0.00, 0.55, None),
    "neutronium":      ("poppy",           0.0, 0.00, 1.30, None),
    "cosmicNeutronium":("starWart",      230.0, 0.25, 0.65, None),
    "kevlar":          ("fertilia",       55.0, 0.65, 1.10, None),
    "infinityCatalyst":("zomplant",      200.0, 0.20, 1.20, None),
    "infinity":        ("godOfThunder",   50.0, 0.35, 1.35, None),

    # 0.0.16 Thaumcraft wheat crops (donors are 4-stage crops not used as donors before)
    "attunedWheat":      ("glowshroom",     192.0, 1.00, 1.05, None),
    "eldritchWheat":     ("trollplant",     273.0, 1.00, 1.05, None),
    "esotericWheat":     ("creeperweed",     23.0, 1.00, 1.05, None),
    "mysteriousWheat":   ("purpleTulip",    270.0, 1.00, 1.05, None),
    "arcaneWheat":       ("grape",          295.0, 1.00, 1.05, None),
    "charmedWheat":      ("tea",            179.0, 1.00, 1.05, None),
    "enchantedWheat":    ("moss",           124.0, 1.00, 1.05, 124.0),
    "supernaturalWheat": ("pumpkin",         23.0, 1.00, 1.05, None),
    "etherealWheat":     ("redstraw",         0.0, 1.00, 1.05, None),
    "infernalWheat":     ("redMushroom",      0.0, 1.00, 1.05, None),
    "visWheat":          ("oilBerry",       210.0, 1.00, 1.05, None),
    "rejuvenatingWheat": ("spanishMoss",    188.0, 1.00, 1.05, None),
    "empoweringWheat":   ("weed",           142.0, 1.00, 1.05, 142.0),
}


def rehue(pixel, hue, sat_mul, val_mul, foliage_hue):
    """Returns pixel with its hue replaced, keeping the donor's shading."""
    r, g, b, a = pixel
    if a == 0:
        return pixel

    h, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
    h *= 360.0

    # Foliage is shared with every base mod crop, so by default it stays as the donor drew it.
    # Green crops override this with their own foliage hue, see the table above.
    if FOLIAGE_MIN <= h <= FOLIAGE_MAX and s > 0.15:
        if foliage_hue is None:
            return pixel
        hue = foliage_hue

    s = min(1.0, s * sat_mul)
    l = min(1.0, l * val_mul)

    nr, ng, nb = colorsys.hls_to_rgb(hue / 360.0, l, s)
    return (int(round(nr * 255)), int(round(ng * 255)), int(round(nb * 255)), a)


def pixels_of(img):
    """Pillow 14 removes im.getdata(); get_flattened_data replaces it."""
    getter = getattr(img, "get_flattened_data", None)
    return list(getter() if getter else img.getdata())


def main():
    for crop_id, (donor, hue, sat_mul, val_mul, foliage_hue) in CROPS.items():
        src_dir = os.path.join(REF, donor)
        dst_dir = os.path.join(OUT, crop_id)
        os.makedirs(dst_dir, exist_ok=True)

        for stage in (1, 2, 3, 4):
            src = os.path.join(src_dir, "%d.png" % stage)
            img = Image.open(src).convert("RGBA")
            if img.size != (16, 16):
                raise SystemExit("%s is %s, expected 16x16" % (src, img.size))

            out = Image.new("RGBA", (16, 16))
            out.putdata([rehue(px, hue, sat_mul, val_mul, foliage_hue) for px in pixels_of(img)])

            # The base mod ships palette PNGs; convert keeps the file small and matches that.
            out.convert("P", palette=Image.ADAPTIVE, colors=32).save(
                os.path.join(dst_dir, "%d.png" % stage), optimize=True
            )

        print("wrote %s (%s)" % (crop_id, donor))


if __name__ == "__main__":
    main()
