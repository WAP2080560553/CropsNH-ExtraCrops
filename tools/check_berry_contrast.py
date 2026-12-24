"""Measures how far apart the generated berries are, so the GASES table can be tuned.

This is a design aid, not a build step. It answers one question: with the current GASES table, could
a player tell two berries apart in a seed analyzer preview at 16x16? Two berries that look alike are
a real defect, because the whole point of a distinct crop is that the fruit identifies it.

The metric is the mean colour of the fruit pixels, in RGB, and the distance is plain Euclidean. It is
deliberately crude: perceptual metrics would be better but would also suggest precision this needs.
Anything under about 50 reads as "the same berry in two shades" at this size, and the script fails
below MIN_DISTANCE so a future table edit cannot quietly reintroduce a collision.

Run with the bundled Python (needs Pillow):
    python check_berry_contrast.py
"""

import colorsys
import itertools
import os
import sys

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
RES = os.path.join(HERE, "..", "src", "main", "resources", "assets", "cropsnhextra", "textures")
ITEMS = os.path.join(RES, "items", "materialLeaf")
CUSTOM_ITEMS = os.path.join(RES, "items")

# Fails the run when two berries come out closer than this in RGB.
MIN_DISTANCE = 50.0

# Colours the donor draws the stem and the foliage in. They are shared by every berry, so they carry
# no information about which berry it is and are excluded from the comparison.
SHARED = {
    (79, 50, 20), (91, 64, 18), (112, 82, 29), (150, 118, 49),          # stem and twigs
    (29, 56, 34), (24, 46, 28), (41, 82, 48), (40, 98, 64),             # foliage
    (34, 67, 40), (38, 75, 44),
}


def fruit_mean(path):
    """Mean RGB of the fruit pixels in one item sprite."""
    img = Image.open(path).convert("RGBA")
    getter = getattr(img, "get_flattened_data", None)
    pixels = list(getter() if getter else img.getdata())
    fruit = [px[:3] for px in pixels if px[3] != 0 and px[:3] not in SHARED]
    if not fruit:
        raise SystemExit("%s has no fruit pixels; did the donor change?" % path)
    return tuple(sum(c[i] for c in fruit) / len(fruit) for i in range(3))


def main():
    # The item folder also holds the material leaves of the solid crops. They are a different shape and a
    # different palette, and comparing them against berries says nothing about whether a player can tell two
    # berries apart, so only the berry sprites take part in the check.
    paths = {}
    for folder in (ITEMS, CUSTOM_ITEMS):
        for name in sorted(os.listdir(folder)):
            if name.endswith("Berry.png"):
                paths.setdefault(os.path.splitext(name)[0], os.path.join(folder, name))
    names = sorted(paths)
    means = {}
    print("%-16s %-22s %s" % ("berry", "mean fruit rgb", "hls"))
    for name in names:
        rgb = fruit_mean(paths[name])
        means[name] = rgb
        h, l, s = colorsys.rgb_to_hls(rgb[0] / 255.0, rgb[1] / 255.0, rgb[2] / 255.0)
        print("%-16s rgb(%3.0f,%3.0f,%3.0f)      h=%5.1f l=%.3f s=%.3f" % (name, *rgb, h * 360, l, s))

    print()
    pairs = []
    for a, b in itertools.combinations(sorted(means), 2):
        distance = sum((x - y) ** 2 for x, y in zip(means[a], means[b])) ** 0.5
        pairs.append((distance, a, b))

    print("closest pairs:")
    for distance, a, b in sorted(pairs)[:10]:
        print("  %6.1f  %s / %s" % (distance, a, b))

    worst = min(pairs)
    print()
    if worst[0] < MIN_DISTANCE:
        print("FAIL: %s and %s are only %.1f apart (minimum %.1f)" % (worst[1], worst[2], worst[0], MIN_DISTANCE))
        return 1

    print("ok: closest pair is %.1f apart (minimum %.1f)" % (worst[0], MIN_DISTANCE))
    return 0


if __name__ == "__main__":
    sys.exit(main())
