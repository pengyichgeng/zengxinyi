import sys
sys.stdout.reconfigure(encoding='utf-8')
import os
from PIL import Image

def rgb_to_hsl(r, g, b):
    r, g, b = r/255.0, g/255.0, b/255.0
    mx = max(r, g, b)
    mn = min(r, g, b)
    h = s = l = (mx + mn) / 2
    if mx == mn:
        h = s = 0
    else:
        d = mx - mn
        s = d / (2 - mx - mn) if l > 0.5 else d / (mx + mn)
        if mx == r:
            h = ((g - b) / d + (6 if g < b else 0)) / 6
        elif mx == g:
            h = ((b - r) / d + 2) / 6
        else:
            h = ((r - g) / d + 4) / 6
    return (h, s, l)

def hsl_to_rgb(h, s, l):
    if s == 0:
        return (int(l*255), int(l*255), int(l*255))
    def hue2rgb(p, q, t):
        if t < 0: t += 1
        if t > 1: t -= 1
        if t < 1/6: return p + (q - p) * 6 * t
        if t < 1/2: return q
        if t < 2/3: return p + (q - p) * (2/3 - t) * 6
        return p
    q = l * (1 + s) if l < 0.5 else l + s - l * s
    p = 2 * l - q
    return (int(hue2rgb(p, q, h + 1/3) * 255),
            int(hue2rgb(p, q, h) * 255),
            int(hue2rgb(p, q, h - 1/3) * 255))

def shift_pixel(pixel, is_rgba=False):
    if is_rgba and pixel[3] == 0:
        return pixel
    r, g, b = pixel[0], pixel[1], pixel[2]
    h, s_val, l = rgb_to_hsl(r, g, b)
    # 黄色/金色范围
    if 0.06 < h < 0.20 and s_val > 0.15 and l > 0.15 and l < 0.92:
        h = h + 0.28  # 黄->青绿
        if h > 1.0: h -= 1.0
        s_val = min(s_val * 1.2, 1.0)
        nr, ng, nb = hsl_to_rgb(h, s_val, l)
        if is_rgba:
            return (nr, ng, nb, pixel[3])
        return (nr, ng, nb)
    # 蓝色范围 (message_active 等)
    if 0.55 < h < 0.70 and s_val > 0.2:
        h = 0.38  # 固定为青绿色
        nr, ng, nb = hsl_to_rgb(h, s_val, l)
        if is_rgba:
            return (nr, ng, nb, pixel[3])
        return (nr, ng, nb)
    return pixel

tabbar_dir = 'd:/外包/二手交易4.0源码/uniapp-ershou/static/tabbar'
out_dir = 'd:/外包/二手交易4.0源码/uniapp-ershou/static/tabbar-green'
os.makedirs(out_dir, exist_ok=True)

for f in sorted(os.listdir(tabbar_dir)):
    path = os.path.join(tabbar_dir, f)
    img = Image.open(path)
    # P模式转RGBA
    if img.mode == 'P':
        img = img.convert('RGBA')
    elif img.mode != 'RGBA':
        img = img.convert('RGBA')
    
    pixels = img.load()
    w, h = img.size
    for y in range(h):
        for x in range(w):
            pixels[x, y] = shift_pixel(pixels[x, y], True)
    
    out_path = os.path.join(out_dir, f)
    img.save(out_path, optimize=True)
    print(f'转换成功: {f}')

print(f'\n完成! 文件保存在: {out_dir}')