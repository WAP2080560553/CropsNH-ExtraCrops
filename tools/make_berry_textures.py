"""Generates the textures for the gas berry and fuel berry crops this addon adds.

The berries are meant to sit next to the base mod's own oilBerry: same plant, same fruit, only the
juice inside differs. So every berry copies oilBerry pixel for pixel and re-colours only the fruit,
leaving the stem and the foliage exactly as the donor drew them.

Which pixels are the fruit is decided by saturation. oilBerry's sprite is drawn in three separate
materials and each has its own saturation band, so no hue guesswork is needed:

  - saturation <= 0.15 : the fruit. oilBerry draws its berries as pure greys - six lightness steps
                         from 0.00 to 0.20 - because they are black oil berries. This is the only
                         desaturated material in the sprite.
  - saturation ~0.6    : the stem and the twigs, a brown. Left alone, so every berry keeps oilBerry's
                         own brown stalk.
  - saturation ~0.35   : the foliage, a green. Foliage is shared across the base mod's crops, so
                         keeping it identical is what makes these read as oilBerry variants rather
                         than as unrelated plants.

Stem and foliage are both well above the fruit's saturation, so one threshold separates them and
there is no hue test to get wrong. An earlier version of this script did classify by hue and had the
rule backwards: it re-coloured the brown stem and preserved the grey fruit, which produced a white
stalk carrying black berries. Anything that reintroduces a hue test here will make the same mistake.

The fruit cannot be re-coloured the way the ore crops are. Those take a coloured accent and swap its
hue while keeping its lightness, which works because the accent already carries a visible colour. The
berries carry no colour at all: they are near-black greys, and swapping the hue of a grey leaves a
grey. Their lightness ramp has to be *replaced* instead of modulated - each berry is redrawn in its
gas's own hue and saturation, and the donor's six grey steps are stretched across a lightness range
chosen per gas so the fruit reads as that gas. That is why the table below carries an explicit
lightness range rather than a lightness function.

A consequence worth knowing: stages 1 to 3 of oilBerry hold no fruit pixels at all (the berries only
appear in stage 4), so those three stages come out identical to the donor for every gas. The plants
are meant to be told apart by their fruit, which is also the only stage a player harvests.

The gases themselves need different treatments, see GASES. The table was tuned so that no two
berries are easy to confuse: check_berry_contrast.py measures the fruit colours actually written and
fails when the closest pair drops below 50 in RGB distance. The first table written here had
hydrogen and xenon only 27 apart - the same berry in two shades of blue - which is what that check
exists to catch. Re-run it after touching GASES.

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

# Pixels at or below this saturation are the fruit. It is the only desaturated material in oilBerry:
# the stem sits at ~0.6 and the foliage at ~0.35, so the gap is wide and no tuning is needed.
BERRY_MAX_SAT = 0.15

# The lightness range the donor's fruit pixels occupy: six steps, 0.00 to 0.20. check_donor() fails
# loudly if oilBerry ever stops matching this, because the stretch below assumes it.
BERRY_L_MIN = 0.00
BERRY_L_MAX = 0.20


# id -> (target hue, target saturation, lightness at the darkest fruit pixel, lightness at the
#        brightest)
#
# Saturation is absolute here, not a multiplier as in make_textures.py, because the donor's fruit has
# no saturation to multiply: it is grey. 0.00 therefore means a pure white-to-grey ramp, which is
# what oxygen wants.
#
# The hues follow the colour GT draws each gas in, so a berry matches the gas it yields. Where two
# gases share a GT colour (xenon and oganesson are the same RGBA triple in BartWorks) the berry hues
# are pulled apart, because two crops with identical berries would be indistinguishable in a seed
# analyzer preview.
#
# Two gases sit at hue 0 and are told apart by saturation alone: oxygen is desaturated to zero
# (a hue at 0 degrees that kept its saturation would have come out blood red, the one thing a gas
# called oxygen must not be) while neon keeps 0.80, because the red of a neon discharge tube is
# exactly what it should look like.
#
# The lightness pair is where the gas's own brightness lives. Benzene is nearly black, so its ramp
# stays low; oxygen is white, so its ramp stays high. Both ends are kept clear of 0 and 1 so the
# darkest step still reads as a shadow rather than a hole, and the brightest as a highlight rather
# than a flat white.
GASES = {
    # --- shipped with the first release ---
    "oxygenBerry":   (  0.0, 0.00, 0.74, 1.00),
    "hydrogenBerry": (222.0, 0.85, 0.34, 0.72),
    "chlorineBerry": (180.0, 0.78, 0.14, 0.52),

    # --- fuel gases ---
    # natural gas burns with a pale warm flame, so it gets a cream rather than oxygen's neutral
    # white; the low saturation is what keeps the two apart at 16x16.
    "naturalGasBerry": (45.0, 0.42, 0.54, 0.94),
    # benzene is the dark one. Its ramp tops out at 0.22 so the fruit stays near-black at every
    # step, which is what the gas looks like in a tank.
    "benzeneBerry":    (300.0, 0.25, 0.02, 0.22),

    # --- atmospheric gases ---
    # nitrogen is the pale blue of a liquid nitrogen dewar, so it is desaturated on purpose: at full
    # saturation it collided with hydrogen, which is the one berry it must not be mistaken for.
    "nitrogenBerry": (200.0, 0.26, 0.50, 0.90),
    "heliumBerry":   (58.0,  0.82, 0.44, 0.86),
    "argonBerry":    (130.0, 0.52, 0.22, 0.62),
    "radonBerry":    (315.0, 0.58, 0.24, 0.62),

    # --- the noble gases only BartWorks defines ---
    # neon is the bright red of a discharge tube; krypton the yellow-green of its own emission line;
    # xenon the indigo of a xenon lamp; oganesson is the synthetic one, so it is the dullest of the
    # four rather than the brightest - and it is kept a mid violet rather than a dark one, because
    # a dark violet sat right on top of xenon's indigo.
    "neonBerry":      (  0.0, 0.80, 0.32, 0.70),
    "kryptonBerry":   ( 92.0, 0.62, 0.32, 0.74),
    "xenonBerry":     (238.0, 0.65, 0.16, 0.44),
    "oganessonBerry": (270.0, 0.30, 0.38, 0.74),

    # --- the two refinery fuels ---
    # These are liquids, not gases, and they are the pair most at risk of being confused with something
    # already in the set: fuel is a warm brown-amber and so are natural gas (pale cream), helium (yellow)
    # and the donor's own stem. Light fuel is therefore pushed to a saturated golden amber that none of
    # those reach, and heavy fuel to a dark red-brown that sits between benzene's near-black and light
    # fuel's amber in hue but well below either in lightness.
    "lightFuelBerry": (34.0, 0.85, 0.30, 0.78),
    "heavyFuelBerry": (12.0, 0.60, 0.18, 0.44),

    # --- the chemical berries ---
    # These are acids, gases and refined fuels built from the berries above. Each was picked to sit
    # clear of every other berry in the set (check_berry_contrast.py: closest pair 58 apart, minimum
    # 50) rather than to imitate a GT fluid colour exactly - the point is that the seed analyzer can
    # tell them apart.
    # diesel is the middle cut of the oil line: a muted warm brown, darker than light fuel and
    # browner than heavy fuel's red.
    "dieselBerry":           ( 42.0, 0.40, 0.30, 0.65),
    # nitric acid is an olive-yellow gas: dark olive up to a bright yellow-green.
    "nitricAcidBerry":       ( 75.0, 0.70, 0.15, 0.35),
    # acetic acid is a vivid vinegar magenta, its brightness pushed up to clear neon and heavy fuel.
    "aceticAcidBerry":       (335.3, 0.80, 0.19, 0.52),
    # hydric sulfide is a pale mint green, the only green in the set with this lightness.
    "hydricSulfideBerry":    (165.0, 0.70, 0.58, 0.73),
    # sulfuric acid is a vivid violet.
    "sulfuricAcidBerry":     (285.0, 0.80, 0.58, 0.78),
    # ethenone is a bright pink, the only magenta-leaning berry.
    "ethenoneBerry":         (325.0, 0.90, 0.58, 0.93),
    # tetranitromethane is the explosive one: a dark olive to bright yellow ramp.
    "tetranitromethaneBerry": (55.0, 0.90, 0.15, 0.50),
    # high cetane diesel is a bright orange, pushed away from light fuel's amber by its lightness.
    "highCetaneDieselBerry": ( 20.0, 0.80, 0.58, 0.83),
    # high octane gasoline is a vivid orange-red, matching the 0xFFA500 dye of the GregTech material.
    "highOctaneGasolineBerry": (15.0, 1.00, 0.50, 0.65),
    # combustion promoter is the generator additive; a vivid spring green sits clear of argon's
    # muted green and hydric sulfide's pale mint in both hue and lightness.
    "combustionPromoterBerry": (150.0, 0.85, 0.34, 0.68),

    # --- the bee themed berries ---
    # honey is a golden amber-yellow. It must clear helium (a pale yellow at hue 58) and light fuel
    # (an amber at hue 34), which sit on either side of it in hue; this saturated golden ramp lands
    # about 76 from its closest neighbour, well above the 50 minimum.
    "honeyBerry": (48.0, 1.00, 0.45, 0.65),

    # --- the 0.0.14 voltage berries ---
    # fluorine is a pale yellow-green gas in GT, so its berry is a light, low-saturation green that sits
    # clear of krypton's saturated yellow-green and of oxygen's pure white ramp.
    "fluorineBerry": (185.0, 1.00, 0.36, 0.64),

    # --- the 0.0.15 endgame berry ---
    # dragon blood is a deep saturated red, kept dark at the low end and crimson at the high end; its
    # hue sits between heavy fuel's red-brown and acetic acid's magenta.
    "dragonBloodBerry": (350.0, 0.90, 0.10, 0.30),
}

# --- the 0.0.19 battery berries ---
# One berry per voltage tier from LV to MAX (the ULV tier was retired in 0.0.21). The hue and
# saturation come from GT's own tier colour (TIER_COLORS): red UMV, dark green LV/UV, gold MV,
# yellow HV, dark grey EV, blue IV, light purple LuV, aqua ZPM, dark red UHV/UXV, dark purple UEV,
# dark blue UIV, white MAX.
#
# GT gives two remaining pairs of tiers the exact same colour (LV/UV, UHV/UXV). Those pairs keep
# the tier's hue and saturation but are pulled apart in lightness, otherwise the seed analyzer would
# show two identical berries. Every other berry is centred on its tier colour's own lightness.
#
# Once the berries became their own materialLeaf items they entered check_berry_contrast.py, and
# several of the first ramps sat within 50 of an older berry that shares their hue family: UHV was
# almost dragonBlood, MV was almost lightFuel, HV was almost helium, UMV was almost high cetane
# diesel, UXV was almost neon, and MAX was literally oxygen's white. The ramps below are the
# tier-coloured lightness positions that clear every other berry (closest battery pair is 52.9
# apart, minimum 50): UHV/UXV are split by lightness as before, and the shared tier
# colours stay on their own hue and saturation throughout.
#
# The battery berries are harvested as their own materialLeaf items, so both the four crop stick stages
# and the item sprite are written for them.
BATTERY_BERRIES = {
    # --- tier colours shared by two tiers: split by lightness ---
    # LV/UV share #00AA00: LV is the dark tier green, UV the bright green.
    "lvBatteryBerry":  (120.0, 1.00, 0.10, 0.40),
    # UHV/UXV share #AA0000: UHV sits on the tier dark red, UXV is the vivid red.
    "uhvBatteryBerry": (  0.0, 1.00, 0.21, 0.51),
    # --- the single-tier colours ---
    "mvBatteryBerry":  ( 40.0, 1.00, 0.38, 0.58),
    "hvBatteryBerry":  ( 60.0, 1.00, 0.67, 0.97),
    "evBatteryBerry":  (  0.0, 0.00, 0.18, 0.48),
    "ivBatteryBerry":  (240.0, 1.00, 0.57, 0.87),
    "luvBatteryBerry": (300.0, 1.00, 0.50, 0.80),
    "zpmBatteryBerry": (180.0, 1.00, 0.50, 0.80),
    "uevBatteryBerry": (300.0, 1.00, 0.21, 0.51),
    "uivBatteryBerry": (240.0, 1.00, 0.21, 0.51),
    # MAX is pure white, so its ramp is nearly flat to stay clear of oxygen's white-grey ramp.
    "maxBatteryBerry": (  0.0, 0.00, 0.96, 1.00),
    # --- second half of the shared pairs (UMV keeps the pale pink version of #FF5555) ---
    "uvBatteryBerry":  (120.0, 1.00, 0.36, 0.66),
    "umvBatteryBerry": (  0.0, 1.00, 0.72, 1.00),
    "uxvBatteryBerry": (  0.0, 1.00, 0.39, 0.59),
}

# --- the 0.3.0 naquadah fuel berries ---
# Mk-I .. Mk-VI yield GoodGenerator's naquadah-based fuels. The ramps are picked to clear every
# existing berry in check_berry_contrast.py (minimum 50 apart) while reading as one family: violet,
# magenta, indigo, cyan, dark teal-green and gold.
NAQUADAH_FUEL_BERRIES = {
    "naquadahFuelBerryMkI":   (270.0, 0.60, 0.22, 0.52),
    "naquadahFuelBerryMkII":  (310.0, 0.65, 0.24, 0.55),
    "naquadahFuelBerryMkIII": (230.0, 0.65, 0.22, 0.50),
    "naquadahFuelBerryMkIV":  (190.0, 0.60, 0.24, 0.52),
    "naquadahFuelBerryMkV":   (170.0, 0.55, 0.18, 0.42),
    "naquadahFuelBerryMkVI":  ( 50.0, 0.70, 0.30, 0.62),
}


def recolour(pixel, hue, sat, l_lo, l_hi):
    """Returns pixel with its fruit redrawn in the gas's colour, stem and foliage untouched."""
    r, g, b, a = pixel
    if a == 0:
        return pixel

    h, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)

    # Stem, twigs and foliage all carry real saturation, so they keep the donor's own colours.
    if s > BERRY_MAX_SAT:
        return pixel

    # Stretch the donor's grey ramp onto the gas's lightness range, keeping each step's position.
    t = (l - BERRY_L_MIN) / (BERRY_L_MAX - BERRY_L_MIN)
    t = min(1.0, max(0.0, t))
    new_l = l_lo + t * (l_hi - l_lo)

    nr, ng, nb = colorsys.hls_to_rgb(hue / 360.0, new_l, sat)
    return (int(round(nr * 255)), int(round(ng * 255)), int(round(nb * 255)), a)


def pixels_of(img):
    """Pillow 14 removes im.getdata(); get_flattened_data replaces it."""
    getter = getattr(img, "get_flattened_data", None)
    return list(getter() if getter else img.getdata())


def check_donor(path, pixels):
    """Fails if the donor's fruit pixels no longer sit in the lightness band the stretch assumes."""
    for r, g, b, a in pixels:
        if a == 0:
            continue
        _, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
        if s <= BERRY_MAX_SAT and not (BERRY_L_MIN <= l <= BERRY_L_MAX + 1e-9):
            raise SystemExit(
                "%s: fruit pixel with lightness %.4f outside %.2f..%.2f; the donor changed, so "
                "BERRY_L_MIN/BERRY_L_MAX and the GASES ranges need to be revisited"
                % (path, l, BERRY_L_MIN, BERRY_L_MAX)
            )


def save_indexed(img, path):
    """Writes img as a palette PNG without changing a single colour.

    The base mod ships palette PNGs, and these sprites have at most a couple of dozen distinct
    colours, so an indexed file is both smaller and in keeping. Pillow's ADAPTIVE quantiser is not
    used: it is lossy even when the image holds fewer colours than the palette has slots, and it
    merged two of oilBerry's foliage greens into one, which would have made the leaves differ
    slightly from the donor for no reason. The palette is therefore built from the image's own
    colours, so the round trip is exact.

    Index 0 is reserved for fully transparent pixels and is marked as the transparent entry; an
    opaque black pixel gets its own index, so the two never collide.
    """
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


def recolour_file(src_path, dst_path, hue, sat, l_lo, l_hi):
    """Re-colours one 16x16 donor texture and writes it out; returns the donor's pixels."""
    img = Image.open(src_path).convert("RGBA")
    if img.size != (16, 16):
        raise SystemExit("%s is %s, expected 16x16" % (src_path, img.size))

    source = pixels_of(img)
    check_donor(src_path, source)

    out = Image.new("RGBA", (16, 16))
    out.putdata([recolour(px, hue, sat, l_lo, l_hi) for px in source])

    save_indexed(out, dst_path)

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

    # The stem and the foliage must survive untouched: every saturated pixel of the donor has to come
    # back bit for bit, or the "same plant as oilBerry" premise is broken. This also catches a lossy
    # palette round trip, which is how it was found in the first place.
    kept = sum(1 for a, b in zip(source, got) if a[3] != 0 and a == b)
    saturated = sum(
        1 for px in source
        if px[3] != 0 and colorsys.rgb_to_hls(px[0] / 255.0, px[1] / 255.0, px[2] / 255.0)[2] > BERRY_MAX_SAT
    )

    print("%s  %s  %dx%d" % (
        os.path.basename(os.path.dirname(dst_path)),
        os.path.basename(dst_path),
        written.size[0], written.size[1],
    ))
    print("    opaque %d (donor %d)  alpha diffs %d  stem+foliage kept %d/%d" % (
        opaque_out, opaque_src, alpha_diff, kept, saturated))
    for colour, count in Counter(px for px in got if px[3] != 0).most_common():
        print("    %3dx rgb(%3d,%3d,%3d)  %s" % (count, colour[0], colour[1], colour[2],
                                                 describe(colour)))

    if alpha_diff or opaque_out != opaque_src:
        raise SystemExit("%s does not match the donor's alpha channel" % dst_path)
    if kept != saturated:
        raise SystemExit(
            "%s changed %d of the donor's %d stem/foliage pixels; only the fruit may be recoloured"
            % (dst_path, saturated - kept, saturated)
        )

    return alpha_diff


def main():
    for table in (GASES, BATTERY_BERRIES, NAQUADAH_FUEL_BERRIES):
        for berry_id, (hue, sat, l_lo, l_hi) in table.items():
            for stage in STAGES:
                src = os.path.join(REF_CROPS, DONOR, "%d.png" % stage)
                dst = os.path.join(OUT_CROPS, berry_id, "%d.png" % stage)
                report(src, dst, recolour_file(src, dst, hue, sat, l_lo, l_hi))

            src = os.path.join(REF_ITEMS, "%s.png" % DONOR)
            dst = os.path.join(OUT_ITEMS, "%s.png" % berry_id)
            report(src, dst, recolour_file(src, dst, hue, sat, l_lo, l_hi))

            print("wrote %s" % berry_id)


if __name__ == "__main__":
    main()
