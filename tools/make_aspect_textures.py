"""Generates the textures for the Thaumcraft aspect crops.

One crop is registered per Thaumcraft aspect (including aspects added by addons), and every crop uses the
base mod's glowshroom as its plant: the glowshroom sprites are recoloured to the aspect's own colour,
so a field of aspect crops reads as a row of glowshrooms in the colours of the aspects they carry. The
mature glowshroom sprite doubles as the harvested item icon. Seeds need no texture here: the crop uses
the spore seed shape, whose two grayscale spore sprites are tinted at render time by the crop's primary
and secondary colours (the aspect colour and a lightened variant of it).

The donor's lightness range is measured once (DONOR_L_MIN..DONOR_L_MAX) and stretched onto a band
around the aspect colour's own lightness, so dark aspects such as Tenebrae stay visible and bright
aspects such as Weather do not wash out. Hue and saturation always come from the aspect colour, which
means aspects that share a colour (if any) end up with identical textures - the runtime colour is the
single source of truth.

An extra aspectUnknown set is written as the fallback for aspects that are not in the table below (a
new addon registering an aspect at runtime). The crop loader points those at aspectUnknown.

Run with the bundled Python (needs Pillow):
    python make_aspect_textures.py
"""

import colorsys
import os

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
REF_CROPS = os.path.join(
    HERE, "..", "..", "cropsnh-ref", "src", "main", "resources",
    "assets", "cropsnh", "textures", "blocks", "crops",
)
OUT_CROPS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "blocks", "crops")
OUT_ITEMS = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra",
                         "textures", "items", "materialLeaf")

DONOR = "glowshroom"
STAGES = (1, 2, 3, 4, 5)
UNKNOWN_ID = "aspectUnknown"
UNKNOWN_COLOR = 0x8C8C8C

# The donor's opaque pixel lightness range, measured over glowshroom stages 1..5.
DONOR_L_MIN = 0.337
DONOR_L_MAX = 0.657

# tag -> aspect colour (0xRRGGBB). Mirrors the aspects present in GTNH 2.9.2: the 48 base Thaumcraft
# aspects plus the ones added by Forbidden Magic, GregTech, Thaumic Boots, TwistSpaceTechnology,
# MagicBees and Avaritia. The loader itself reads the live aspect registry, so an aspect missing from
# this table still works (it falls back to aspectUnknown), it just has no bespoke sprite.
ASPECTS = {
    "aer":       16777086,   # Air
    "terra":     5685248,    # Earth
    "ignis":     16734721,   # Fire
    "aqua":      3986684,    # Water
    "ordo":      14013676,   # Order, Regularity, Purity
    "perditio":  4210752,    # Entropy, Chaos, Destruction
    "vacuos":    8947848,    # Void
    "lux":       16774755,   # Light
    "tempestas": 16777215,   # Weather
    "motus":     13487348,   # Motion, Animation
    "gelum":     14811135,   # Ice, Frost, Cold
    "vitreus":   8454143,    # Crystal, Glass, Clear
    "victus":    14548997,   # Life
    "venenum":   9039872,    # Poison
    "potentia":  12648447,   # Energy
    "permutatio": 5735255,    # Exchange, Barter
    "metallum":  11908557,   # Metal
    "mortuus":   8943496,    # Death
    "volatus":   15198167,   # Flight
    "tenebrae":  2236962,    # Darkness
    "spiritus":  15461371,   # Soul
    "sano":      16723764,   # Heal, Cure
    "iter":      14702683,   # Travel, Journey
    "alienis":   8409216,    # Alien, Strange, The Eldritch
    "praecantatio": 9896128,    # Magic
    "auram":     16761087,   # Aura
    "vitium":    8388736,    # Taint
    "limus":     129024,     # Slime, Sticky
    "herba":     109568,     # Plant
    "arbor":     8873265,    # Tree, Wood
    "bestia":    10445833,   # Beast
    "corpus":    15615885,   # Flesh
    "exanimis":  3817472,    # Undead
    "cognitio":  16761523,   # Mind, Memory, Cognition
    "sensus":    1038847,    # Senses
    "humanus":   16766912,   # Man
    "messis":    14791537,   # Crop
    "perfodio":  14471896,   # Mine
    "instrumentum": 4210926,    # Tool, Instrument
    "meto":      15641986,   # Harvest
    "telum":     12603472,   # Weapon, Attack, Harm
    "tutamen":   49344,      # Armor, Protection
    "fames":     10093317,   # Hunger
    "lucrum":    15121988,   # Greed, Avarice
    "fabrico":   8428928,    # Craft
    "pannus":    15395522,   # Cloth, Material, Covering
    "machina":   8421536,    # Mechanism, Machine
    "vinculum":  10125440,   # Trap, Imprison
    "luxuria":   16761294,   # Lust, Desire, Excess
    "infernus":  16711680,   # The Nether, Demons, Hellfire
    "superbia":  9845247,    # Pride, Arrogance, Disdain
    "gula":      13999174,   # Gluttony, Consumption, Indulgence
    "invidia":   47616,      # Envy, Jealousy, Insecurity
    "desidia":   7237230,    # Sloth, Laziness, Procrastination
    "ira":       8848388,    # Wrath, Anger, Rage
    "strontio":  15647411,   # Stupidity, Incompetence
    "nebrisum":  15658622,   # Cheatiness, Raiding
    "electrum":  12644078,   # Electricity, Lightning
    "magneto":   12632256,   # Magnetism, Attraction
    "radio":     12648384,   # Radiation
    "custom1":   15659242,   # Equality, Balance, Uniformity
    "custom2":   1774124,    # Insanity, Madness, Craziness
    "custom3":   16250843,   # Beginning, Origin, Source
    "custom4":   2960427,    # Star, Constellation, Heaven
    "custom5":   16771456,   # Glory, Honor, Fame
    "evolutio":  6724095,    # Evolution
    "terminus":  12124160,   # The End of Games, Apocalypse, Grindstones
    "tempus":    11963647,   # Time, Moment, Eternity
    "caelum":    6190287,    # Celestial Space
    "tabernus":  5014889,    # Boots, Traversal
}


def aspect_id(tag):
    """Crop id for an aspect tag, e.g. aer -> aspectAer."""
    return "aspect" + tag[0].upper() + tag[1:]


def recolour(pixel, hue, sat, l_lo, l_hi):
    """Redraws one donor pixel in the aspect colour, preserving the donor's shading."""
    r, g, b, a = pixel
    if a == 0:
        return pixel

    _, l, _ = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
    t = (l - DONOR_L_MIN) / (DONOR_L_MAX - DONOR_L_MIN)
    t = min(1.0, max(0.0, t))
    new_l = l_lo + t * (l_hi - l_lo)

    nr, ng, nb = colorsys.hls_to_rgb(hue / 360.0, new_l, sat)
    return (int(round(nr * 255)), int(round(ng * 255)), int(round(nb * 255)), a)


def pixels_of(img):
    """Pillow 14 removes im.getdata(); get_flattened_data replaces it."""
    getter = getattr(img, "get_flattened_data", None)
    return list(getter() if getter else img.getdata())


def save_indexed(img, path):
    """Writes img as a palette PNG without changing a single colour (exact palette round trip)."""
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


def shade_params(colour):
    """HLS band for an aspect colour: keeps hue/saturation, stretches the donor's shading around l."""
    r = (colour >> 16) & 0xFF
    g = (colour >> 8) & 0xFF
    b = colour & 0xFF
    h, l, s = colorsys.rgb_to_hls(r / 255.0, g / 255.0, b / 255.0)
    l_lo = max(0.08, l - 0.30)
    l_hi = min(1.0, l + 0.25)
    return h * 360.0, s, l_lo, l_hi


def recolour_file(src_path, dst_path, hue, sat, l_lo, l_hi):
    """Re-colours one 16x16 glowshroom sprite and writes it out; returns the donor's pixels."""
    img = Image.open(src_path).convert("RGBA")
    if img.size != (16, 16):
        raise SystemExit("%s is %s, expected 16x16" % (src_path, img.size))

    source = pixels_of(img)
    out = Image.new("RGBA", (16, 16))
    out.putdata([recolour(px, hue, sat, l_lo, l_hi) for px in source])

    save_indexed(out, dst_path)

    written = Image.open(dst_path).convert("RGBA")
    got = pixels_of(written)
    if len(got) != len(source):
        raise SystemExit("%s: pixel count changed" % dst_path)
    alpha_diff = sum(1 for a, b in zip(source, got) if a[3] != b[3])
    if alpha_diff:
        raise SystemExit("%s does not match the donor's alpha channel" % dst_path)
    return source


def write_aspect(aspect_id_value, colour):
    hue, sat, l_lo, l_hi = shade_params(colour)
    for stage in STAGES:
        src = os.path.join(REF_CROPS, DONOR, "%d.png" % stage)
        dst = os.path.join(OUT_CROPS, aspect_id_value, "%d.png" % stage)
        recolour_file(src, dst, hue, sat, l_lo, l_hi)

    src = os.path.join(REF_CROPS, DONOR, "5.png")
    dst = os.path.join(OUT_ITEMS, "%s.png" % aspect_id_value)
    recolour_file(src, dst, hue, sat, l_lo, l_hi)


def main():
    written = 0
    for tag, colour in ASPECTS.items():
        write_aspect(aspect_id(tag), colour)
        written += 1
    write_aspect(UNKNOWN_ID, UNKNOWN_COLOR)
    print("wrote %d aspect texture sets (+ %s fallback)" % (written, UNKNOWN_ID))


if __name__ == "__main__":
    main()
