"""Generates the growth stage textures for the crops this addon adds.

The base mod ships one directory of four 16x16 PNGs per crop, one per growth stage, and its own
notes on making new ones say to copy an existing folder and colourise every stage the same way.
That is what this does: it takes a donor crop's stages, keeps the green foliage untouched, and
re-hues everything else to the target colour. Foliage is shared across all crops in the base mod,
so leaving it alone is what keeps the new plants looking like they belong to the same set.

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

# id -> (donor directory, target hue, saturation multiplier, value multiplier)
#
# The donor decides the silhouette, and it also has to have its accent colour *outside* the foliage
# window or the re-hue below would leave it untouched. Rubyne draws a red crystal cluster on green
# stems, and Ferrofern draws a fern with a brown mineral crust, so both have an accent that is safe
# to recolour. Olivia is not usable: its gem is olivine, i.e. green, and it would come out identical
# to the donor.
CROPS = {
    # gems
    "amethyst":   ("rubyne", 285.0, 1.00, 1.05),
    "topaz":      ("rubyne", 45.0,  1.05, 1.10),
    "opal":       ("rubyne", 185.0, 0.22, 1.45),
    "jade":       ("rubyne", 178.0, 1.30, 1.05),
    "amber":      ("rubyne", 32.0,  1.10, 1.05),
    "blueTopaz":  ("rubyne", 208.0, 1.00, 1.05),
    "grossular":  ("rubyne", 350.0, 1.70, 1.20),
    # industrial minerals and metals
    #
    # Ferrofern's crust is only about 0.25 saturated to begin with, so a multiplier below 1 would
    # wash these out to indistinguishable greys. They are pushed up instead; talc is the one that is
    # genuinely a pale mineral and stays near grey on purpose.
    "borax":      ("ferrofern", 40.0,  0.90, 1.15),
    "cryolite":   ("ferrofern", 195.0, 1.60, 1.15),
    "spodumene":  ("ferrofern", 270.0, 1.80, 1.05),
    "lepidolite": ("ferrofern", 320.0, 1.90, 1.00),
    "zeolite":    ("ferrofern", 60.0,  1.40, 1.15),
    "talc":       ("ferrofern", 201.0, 0.18, 1.35),
    "chrome":     ("ferrofern", 232.0, 1.60, 1.10),
    "magnesium":  ("ferrofern", 5.0,   1.20, 1.20),
}


def rehue(pixel, hue, sat_mul, val_mul):
    """Returns pixel with its hue replaced, keeping the donor's shading."""
    r, g, b, a = pixel
    if a == 0:
        return pixel

    h, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
    h *= 360.0

    # Foliage is shared with every base mod crop, so it stays as the donor drew it.
    if FOLIAGE_MIN <= h <= FOLIAGE_MAX and s > 0.15:
        return pixel

    s = min(1.0, s * sat_mul)
    l = min(1.0, l * val_mul)

    nr, ng, nb = colorsys.hls_to_rgb(hue / 360.0, l, s)
    return (int(round(nr * 255)), int(round(ng * 255)), int(round(nb * 255)), a)


def main():
    for crop_id, (donor, hue, sat_mul, val_mul) in CROPS.items():
        src_dir = os.path.join(REF, donor)
        dst_dir = os.path.join(OUT, crop_id)
        os.makedirs(dst_dir, exist_ok=True)

        for stage in (1, 2, 3, 4):
            src = os.path.join(src_dir, "%d.png" % stage)
            img = Image.open(src).convert("RGBA")
            if img.size != (16, 16):
                raise SystemExit("%s is %s, expected 16x16" % (src, img.size))

            out = Image.new("RGBA", (16, 16))
            out.putdata([rehue(px, hue, sat_mul, val_mul) for px in img.getdata()])

            # The base mod ships palette PNGs; convert keeps the file small and matches that.
            out.convert("P", palette=Image.ADAPTIVE, colors=32).save(
                os.path.join(dst_dir, "%d.png" % stage), optimize=True
            )

        print("wrote %s (%s)" % (crop_id, donor))


if __name__ == "__main__":
    main()
