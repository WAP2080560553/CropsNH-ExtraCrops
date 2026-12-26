"""Generates the eight-stage circuit board crop sprites (six stage textures per tier).

Growth follows EnderIOAddons' capacitor crop: stages 0-2 share a small board, stages 3-7 grow
through five larger boards, and stages 1-5 are vertical animation strips driven by .mcmeta
glow/spark frames. Each board is a dark PCB with tier-coloured border, traces and gold pads.

Run with the bundled Python (needs Pillow):
    python make_circuit_board_textures.py
"""

import json
import math
import os

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
OUT_CROPS = os.path.join(
    HERE, "..", "src", "main", "resources", "assets", "cropsnhextra", "textures", "blocks", "crops"
)

# Same order and colours as ExtraCropBaseBatteryBerry.TIER_COLORS (ULV .. MAX).
TIERS = [
    ("circuitBoardULV", 0xFF5555),
    ("circuitBoardLV", 0x00AA00),
    ("circuitBoardMV", 0xFFAA00),
    ("circuitBoardHV", 0xFFFF55),
    ("circuitBoardEV", 0x555555),
    ("circuitBoardIV", 0x5555FF),
    ("circuitBoardLuV", 0xFF55FF),
    ("circuitBoardZPM", 0x55FFFF),
    ("circuitBoardUV", 0x00AA00),
    ("circuitBoardUHV", 0xAA0000),
    ("circuitBoardUEV", 0xAA00AA),
    ("circuitBoardUIV", 0x0000AA),
    ("circuitBoardUMV", 0xFF5555),
    ("circuitBoardUXV", 0xAA0000),
    ("circuitBoardMAX", 0xFFFFFF),
]

# Stage 0-2 use stage0; stages 3,4,5,6,7 use stage1..stage5.
STAGE_SIZES = [4, 6, 8, 10, 12, 14]
STAGE_FRAMES = [1, 9, 12, 6, 10, 10]

# Frame lists copied from EnderIOAddons darkplant1..5 .mcmeta files.
STAGE_MCMETA = {
    1: [{"index": 0, "time": 200}, 1, 2, 3, 4,
        {"index": 5, "time": 2}, {"index": 6, "time": 2}, {"index": 7, "time": 2}, {"index": 8, "time": 5}],
    2: [{"index": 0, "time": 50}, {"index": 1, "time": 10}, {"index": 0, "time": 50}, {"index": 1, "time": 10},
        2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
    3: [{"index": 0, "time": 50}, {"index": 1, "time": 3}, {"index": 2, "time": 3}, {"index": 3, "time": 3},
        {"index": 4, "time": 5}, {"index": 5, "time": 3}],
    4: [{"index": 0, "time": 30}, 1, 2, 3, 4, 5, 6, 7, 8, {"index": 9, "time": 2}, 8, 7, 6, 5, 4, 3, 2, 1],
    5: [{"index": 0, "time": 50}, 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3, 4, 5, 6, 7, 8, 9,
        {"index": 0, "time": 50}, 9, 8, 7, 6, 5, 4, 3, 2, 1, 9, 8, 7, 6, 5, 4, 3, 2, 1, 9, 8, 7, 6, 5, 4, 3, 2, 1],
}

NEAREST = getattr(Image, "Resampling", Image).NEAREST


def rgb(color):
    return ((color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF)


def mix(a, b, t):
    return tuple(int(round(a[i] + (b[i] - a[i]) * t)) for i in range(3))


def draw_board_base(color, tier_index):
    """Draws the 14x14 PCB; each stage is this board nearest-neighbour scaled down."""
    img = Image.new("RGBA", (14, 14), (0, 0, 0, 0))
    px = img.load()

    c = rgb(color)
    base = mix((14, 22, 18), c, 0.22)
    trace = mix(c, (255, 255, 255), 0.55)
    border = c
    gold = (238, 198, 88)
    ic_body = (24, 24, 28)
    ic_inner = (42, 42, 48)

    for y in range(14):
        for x in range(14):
            px[x, y] = base + (255,)

    for i in range(14):
        px[i, 0] = border + (255,)
        px[i, 13] = border + (255,)
        px[0, i] = border + (255,)
        px[13, i] = border + (255,)

    for ox, oy in ((1, 1), (11, 1), (1, 11), (11, 11)):
        for dx in (0, 1):
            for dy in (0, 1):
                px[ox + dx, oy + dy] = gold + (255,)

    for y in range(5, 9):
        for x in range(5, 9):
            px[x, y] = ic_body + (255,)
    for i in range(5, 9):
        px[i, 5] = trace + (255,)
        px[i, 8] = trace + (255,)
        px[5, i] = trace + (255,)
        px[8, i] = trace + (255,)
    for y in range(6, 8):
        for x in range(6, 8):
            px[x, y] = ic_inner + (255,)
    px[6, 6] = (230, 230, 230, 255)

    traces = [
        [(3, 2), (3, 3), (4, 3), (4, 4), (5, 4)],
        [(10, 2), (10, 3), (9, 3), (9, 4), (8, 4)],
        [(3, 11), (3, 10), (4, 10), (4, 9), (5, 9)],
        [(10, 11), (10, 10), (9, 10), (9, 9), (8, 9)],
    ]
    for points in traces:
        for x, y in points:
            px[x, y] = trace + (255,)

    marker = tier_index % 5
    for i in range(marker + 1):
        px[4 + i, 1] = gold + (255,)

    return img


def frame_glow(stage, frame_index):
    if stage == 1:
        return 0.25 + 0.35 * math.sin(math.pi * frame_index / 8.0)
    if stage == 2:
        return 0.20 + 0.45 * abs(math.sin(math.pi * frame_index / 11.0))
    if stage == 3:
        return 0.25 + 0.50 * math.sin(math.pi * frame_index / 5.0)
    if stage == 4:
        return 0.20 + 0.40 * math.sin(math.pi * frame_index / 9.0)
    return 0.35 + 0.45 * math.sin(math.pi * frame_index / 9.0)


def draw_sparks(img, color, tier_index, stage, frame_index, x0, y0, size):
    if stage == 2 and frame_index < 2:
        return
    if stage not in (2, 4, 5):
        return
    px = img.load()
    c = rgb(color)
    bright = mix(c, (255, 255, 255), 0.65)
    frames = STAGE_FRAMES[stage]
    if stage == 2:
        phase = (frame_index - 2) / float(max(1, frames - 3))
        count = 4
    else:
        phase = frame_index / float(max(1, frames - 1))
        count = 3 if stage == 4 else 5

    for k in range(count):
        # Deterministic horizontal lane and a phase offset so particles rise in a loose stream.
        lane = (k * 5 + tier_index * 3) % max(1, size - 2)
        sx = x0 + 1 + lane
        if stage == 2:
            rise = int(round(phase * (size + 4))) - k
            sy = y0 - 1 - rise + ((k * 2) % 3)
        elif stage == 4:
            side = -1 if k % 2 == 0 else 1
            sx = x0 + (size // 2) + side * (size // 2 + 1)
            sy = y0 + size - 1 - ((frame_index * 2 + k * 3) % max(1, size + 1))
        else:
            orbit = (phase * 2.0 * math.pi) + (k * 2.0 * math.pi / count)
            sx = x0 + size // 2 + int(round(math.cos(orbit) * (size / 2.0 + 1.5)))
            sy = y0 + size // 2 + int(round(math.sin(orbit) * (size / 2.0 + 1.5)))
        if 0 <= sx < 16 and 0 <= sy < 16:
            px[sx, sy] = bright + (255,)
            if sy + 1 < 16 and stage == 2:
                px[sx, sy + 1] = c + (170,)


def make_frame(color, tier_index, stage, frame_index):
    size = STAGE_SIZES[stage]
    base = draw_board_base(color, tier_index).resize((size, size), NEAREST)
    x0 = (16 - size) // 2
    y0 = 16 - size

    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    if stage > 0:
        glow = int(max(0.0, min(1.0, frame_glow(stage, frame_index))) * 190)
        if glow > 0:
            c = rgb(color)
            bp = base.load()
            out = img.load()
            for by in range(size):
                for bx in range(size):
                    if bp[bx, by][3] == 0:
                        continue
                    for dx, dy in ((-1, 0), (1, 0), (0, -1), (0, 1)):
                        gx = x0 + bx + dx
                        gy = y0 + by + dy
                        if 0 <= gx < 16 and 0 <= gy < 16 and out[gx, gy][3] == 0:
                            out[gx, gy] = c + (glow,)
    img.alpha_composite(base, (x0, y0))
    draw_sparks(img, color, tier_index, stage, frame_index, x0, y0, size)
    return img


def write_stage(out_dir, stage, color, tier_index):
    frames = STAGE_FRAMES[stage]
    strip = Image.new("RGBA", (16, 16 * frames), (0, 0, 0, 0))
    for f in range(frames):
        strip.paste(make_frame(color, tier_index, stage, f), (0, 16 * f))
    png_path = os.path.join(out_dir, "stage%d.png" % stage)
    strip.save(png_path)
    if stage > 0:
        mcmeta = {"animation": {"frametime": 1, "frames": STAGE_MCMETA[stage]}}
        with open(png_path + ".mcmeta", "w", encoding="utf-8") as fh:
            json.dump(mcmeta, fh, separators=(",", ":"))
            fh.write("\n")


def main():
    for tier_index, (crop_id, color) in enumerate(TIERS):
        out_dir = os.path.join(OUT_CROPS, crop_id)
        os.makedirs(out_dir, exist_ok=True)
        old = os.path.join(out_dir, "board.png")
        if os.path.exists(old):
            os.remove(old)
        for stage in range(6):
            write_stage(out_dir, stage, color, tier_index)
        print("wrote %s stage0..stage5" % out_dir)


if __name__ == "__main__":
    main()
