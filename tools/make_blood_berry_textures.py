"""Generates the blood berry and LP berry textures from the oilBerry donor.

Both berries are custom items (not materialLeaf variants), so their item icons live directly under
textures/items/ instead of textures/items/materialLeaf/. The crop stages and the recolouring rules
are shared with make_berry_textures.py: the donor plant keeps its stem and foliage, only the fruit
is redrawn.

Run with the bundled Python (needs Pillow):
    python make_blood_berry_textures.py
"""

import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)

import make_berry_textures as m  # noqa: E402

OUT_ITEMS = os.path.join(
    HERE, "..", "src", "main", "resources", "assets", "cropsnhextra", "textures", "items"
)

# (hue, sat, l_lo, l_hi): ruby crimson for the blood berry, bright magenta for the LP berry.
BLOOD_MAGIC_BERRIES = {
    "bloodBerry": (335.0, 1.00, 0.35, 0.55),
    "lpBerry": (325.0, 1.00, 0.50, 0.65),
}


def main():
    for berry_id, (hue, sat, l_lo, l_hi) in BLOOD_MAGIC_BERRIES.items():
        for stage in m.STAGES:
            src = os.path.join(m.REF_CROPS, m.DONOR, "%d.png" % stage)
            dst = os.path.join(m.OUT_CROPS, berry_id, "%d.png" % stage)
            m.report(src, dst, m.recolour_file(src, dst, hue, sat, l_lo, l_hi))

        src = os.path.join(m.REF_ITEMS, "%s.png" % m.DONOR)
        dst = os.path.join(OUT_ITEMS, "%s.png" % berry_id)
        m.report(src, dst, m.recolour_file(src, dst, hue, sat, l_lo, l_hi))

        print("wrote %s" % berry_id)


if __name__ == "__main__":
    main()
