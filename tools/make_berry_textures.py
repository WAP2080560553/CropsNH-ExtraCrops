"""Generates the textures for the gas berry crops this addon adds.

Unlike the ore and metal crops in make_textures.py, the berries are meant to sit next to the base
mod's own oilBerry: same plant, same fruit, only the juice inside differs. So instead of picking a
different donor per crop - which is what make_textures.py does to keep fifteen crops from sharing
two silhouettes - every berry copies oilBerry pixel for pixel and re-colours only its brown flesh.
Nothing else moves: the alpha channel, the leaf structure, the grey outline and the shading of each
individual pixel all come straight from the donor.

The re-colour is per pixel rather than per image on purpose. oilBerry's flesh is drawn in three
browns that differ only in lightness (l = 0.19 / 0.21 / 0.28), so keeping each pixel's own l while
swapping the hue is what preserves the highlight-to-shadow ramp. Flattening them to one colour
would have produced a silhouette-shaped blob with no shading at all.

Which pixels to touch is decided by hue, since the berries carry no other channel to go by:

  - saturation <= 0.15 : the black and grey outline/shading, left alone.
  - hue 0..60          : the brown flesh, re-coloured to the gas's hue.
  - hue above 60       : the green foliage, left alone. Foliage is shared across the base mod's
                         crops, so keeping it identical is what makes these read as oilBerry
                         variants rather than as unrelated plants.

The gases themselves need different treatments, see GASES. The three original berries (oxygen,
hydrogen, chlorine) are frozen: their parameters must not change, because those textures have
already shipped. New berries are appended below them.

Run with the bundled Python (needs Pillow):
    python make_berry_textures.py
"""

import colorsys
import os
from collections import Counter

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
REF_CROPS = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "blocks", "crops",
)
REF_ITEMS = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "items", "materialLeaf",
)
OUT_CROPS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "blocks", "crops")
OUT_ITEMS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "items", "materialLeaf")

DONOR = "oilBerry"
STAGES = (1, 2, 3, 4)

# Pixels at or below this saturation are the outline and shading, drawn in pure greys by the donor.
GREY_MAX_SAT = 0.15
# Upper bound of the flesh hue window. oilBerry's flesh sits at 30..41, its foliage at 130..145.
FLESH_MAX_HUE = 60.0


def light_unchanged(l):
    """Keeps the donor's own shading."""
    return l


def light_oxygen(l):
    """Lifts the flesh towards white without letting it saturate.

    oxygen's saturation is already crushed to ~0.09, so at the donor's native lightness the
    berries would come out as mid-grey. Scaling about 0.5 keeps the three donor browns in the same
    order (the darkest stays visibly darker than the brightest) while the added offset moves the
    whole ramp up into the white range.
    """
    return 0.5 + (l - 0.5) * 0.85 + 0.32


def light_chlorine(l):
    """Pulls the flesh down a little.

    Cyan at the donor's lightness reads as a flat, saturated plastic green; dimming it slightly is
    what makes it look like gas rather than paint.
    """
    return l * 0.92


def light_benzene(l):
    """Squeezes the ramp into the dark end.

    Benzene is nearly black. A straight multiply would have collapsed the three flesh browns onto
    each other and lost the shading, so the range is compressed around the darkest flesh value
    instead of scaled: the brightest berry still reads as a highlight, the darkest as a shadow.
    """
    return 0.14 + (l - 0.19) * 1.2


def light_lift(offset, scale=0.9):
    """Brightens about mid-grey, the same shape as light_oxygen with tunable strength."""

    def apply(l):
        return 0.5 + (l - 0.5) * scale + offset

    return apply


def light_dim(factor):
    """Darkens in place, keeping the relative order of the three flesh values."""

    def apply(l):
        return l * factor

    return apply


# id -> (target hue, saturation multiplier, lightness transform)
#
# The hues follow the colour GT draws each gas in, so a berry matches the gas it yields. Where two
# gases share a GT colour (xenon and oganesson are the same RGBA triple in BartWorks) the berry hues
# are pulled apart, because two crops with identical berries would be indistinguishable in a seed
# analyzer preview.
#
# oxygen is desaturated to near-zero on purpose: a hue at 0 degrees that kept its saturation would
# have come out blood red, which is the one thing a gas called oxygen must not be.
GASES = {
    # --- shipped with the first release; do not retune ---
    "oxygenBerry":   (0.0,   0.15, light_oxygen),
    "hydrogenBerry": (225.0, 1.25, light_unchanged),
    "chlorineBerry": (180.0, 1.20, light_chlorine),

    # --- fuel gases ---
    # natural gas burns with a pale warm flame, so it gets a cream rather than oxygen's neutral
    # white; the extra saturation is what keeps the two apart at 16x16.
    "naturalGasBerry": (50.0, 0.30, light_lift(0.28, 0.85)),
    "benzeneBerry":    (280.0, 0.35, light_benzene),

    # --- atmospheric gases ---
    "nitrogenBerry": (195.0, 0.45, light_lift(0.10)),
    "heliumBerry":   (55.0,  0.85, light_lift(0.15)),
    "argonBerry":    (135.0, 0.55, light_unchanged),
    "radonBerry":    (320.0, 0.55, light_lift(0.08)),

    # --- the noble gases only BartWorks defines ---
    # neon is the bright red of a discharge tube; krypton the yellow-green of its own emission line;
    # xenon the indigo of a xenon lamp; oganesson is the synthetic one, so it is the dullest of the
    # four rather than the brightest.
    "neonBerry":     (350.0, 0.75, light_lift(0.05)),
    "kryptonBerry":  (80.0,  0.70, light_lift(0.10)),
    "xenonBerry":    (240.0, 0.65, light_dim(0.95)),
    "oganessonBerry": (270.0, 0.45, light_dim(0.85)),
}


def rehue(pixel, hue, sat_mul, light):
    """Returns pixel with its flesh hue replaced, keeping the donor's shading and foliage."""
    r, g, b, a = pixel
    if a == 0:
        return pixel

    h, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
    h *= 360.0

    # Outline, shadow and foliage are all shared with oilBerry, so they stay exactly as drawn.
    if s <= GREY_MAX_SAT:
        return pixel
    if h > FLESH_MAX_HUE:
        return pixel
    if h < 0.0:  # colorsys never returns negative, but the window is one-sided; keep it explicit.
        return pixel

    s = min(1.0, s * sat_mul)
    l = min(1.0, max(0.0, light(l)))

    nr, ng, nb = colorsys.hls_to_rgb(hue / 360.0, l, s)
    return (int(round(nr * 255)), int(round(ng * 255)), int(round(nb * 255)), a)


def pixels_of(img):
    """Pillow 14 removes im.getdata(); get_flattened_data replaces it."""
    getter = getattr(img, "get_flattened_data", None)
    return list(getter() if getter else img.getdata())


def recolour(src_path, dst_path, hue, sat_mul, light):
    """Re-colours one 16x16 donor texture and writes it out; returns the donor's pixels."""
    img = Image.open(src_path).convert("RGBA")
    if img.size != (16, 16):
        raise SystemExit("%s is %s, expected 16x16" % (src_path, img.size))

    source = pixels_of(img)
    out = Image.new("RGBA", (16, 16))
    out.putdata([rehue(px, hue, sat_mul, light) for px in source])

    # The base mod ships palette PNGs; convert keeps the file small and matches that. Converting
    # from RGBA (not RGB) is what makes Pillow carry the transparent pixels into the transparency
    # chunk instead of painting them black.
    os.makedirs(os.path.dirname(dst_path), exist_ok=True)
    out.convert("P", palette=Image.ADAPTIVE, colors=32).save(dst_path, optimize=True)

    return source


def describe(colour):
    """RGB tuple -> the h/l/s a reviewer needs to see whether a rule fired."""
    h, l, s = colorsys.rgb_to_hls(colour[0] / 255.0, colour[1] / 255.0, colour[2] / 255.0)
    return "h=%5.1f l=%.3f s=%.3f" % (h * 360.0, l, s)


def report(src_path, dst_path, source):
    """Prints the written file's histogram and checks it against the donor's alpha channel."""
    written = Image.open(dst_path).convert("RGBA")
    got = pixels_of(written)

    if len(got) != len(source):
        raise SystemExit("%s: pixel count changed" % dst_path)

    alpha_diff = sum(1 for a, b in zip(source, got) if a[3] != b[3])
    opaque_src = sum(1 for px in source if px[3] != 0)
    opaque_out = sum(1 for px in got if px[3] != 0)

    print("%s  %s  %dx%d" % (
        os.path.basename(os.path.dirname(dst_path)),
        os.path.basename(dst_path),
        written.size[0], written.size[1],
    ))
    print("    opaque %d (donor %d)  alpha diffs %d" % (opaque_out, opaque_src, alpha_diff))
    for colour, count in Counter(px for px in got if px[3] != 0).most_common():
        print("    %3dx rgb(%3d,%3d,%3d)  %s" % (count, colour[0], colour[1], colour[2],
                                                 describe(colour)))

    if alpha_diff or opaque_out != opaque_src:
        raise SystemExit("%s does not match the donor's alpha channel" % dst_path)

    return alpha_diff


def main():
    for berry_id, (hue, sat_mul, light) in GASES.items():
        for stage in STAGES:
            src = os.path.join(REF_CROPS, DONOR, "%d.png" % stage)
            dst = os.path.join(OUT_CROPS, berry_id, "%d.png" % stage)
            report(src, dst, recolour(src, dst, hue, sat_mul, light))

        src = os.path.join(REF_ITEMS, "%s.png" % DONOR)
        dst = os.path.join(OUT_ITEMS, "%s.png" % berry_id)
        report(src, dst, recolour(src, dst, hue, sat_mul, light))

        print("wrote %s" % berry_id)


if __name__ == "__main__":
    main()
