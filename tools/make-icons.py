#!/usr/bin/env python3
"""make-icons.py — يبني أيقونات «أوراقي» من اللوجو المعتمد.
ألوان اللوجو مأخوذة من الصورة نفسها: تيل #01565d/#00494f وذهبي #d2ab34.
الخلفية السوداء في ملف اللوجو بتتشال (keying) وبتتحط مكانها خلفية كريمية.
"""
from PIL import Image

SRC = "assets/logo-source.jpg"
CREAM = (246, 244, 239, 255)
MARK_BOX = (238, 256, 787, 769)  # حدود العلامة (تيل/ذهبي) في الصورة 1024×1024
BLACK_CUTOFF = 34


def mark_rgba():
    src = Image.open(SRC).convert("RGBA")
    mark = src.crop(MARK_BOX)
    px = mark.load()
    w, h = mark.size
    for y in range(h):
        for x in range(w):
            r, g, b, _ = px[x, y]
            if r < BLACK_CUTOFF and g < BLACK_CUTOFF and b < BLACK_CUTOFF:
                px[x, y] = (0, 0, 0, 0)
    return mark


def build(size, out, fill_ratio=0.80, bg=CREAM):
    mark = mark_rgba()
    target = int(size * fill_ratio)
    w, h = mark.size
    scale = target / max(w, h)
    mark = mark.resize((max(1, int(w * scale)), max(1, int(h * scale))), Image.LANCZOS)
    canvas = Image.new("RGBA", (size, size), bg)
    canvas.paste(mark, ((size - mark.size[0]) // 2, (size - mark.size[1]) // 2), mark)
    canvas.convert("RGB").save(out, "PNG", optimize=True)
    print(out, size)


if __name__ == "__main__":
    build(192, "src/icons/icon-192.png")
    build(512, "src/icons/icon-512.png")
    build(512, "src/icons/icon-maskable-512.png", fill_ratio=0.58)
    build(180, "src/icons/apple-touch-icon-180.png")
    build(96, "src/icons/logo-header.png", fill_ratio=0.95)
