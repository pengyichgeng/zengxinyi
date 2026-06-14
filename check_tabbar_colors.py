# 检查 tabbar 图标的颜色
import os
from PIL import Image

d = 'd:/外包/二手交易4.0源码/uniapp-ershou/static/tabbar'
for f in os.listdir(d):
    img = Image.open(os.path.join(d, f))
    if img.mode == 'RGBA':
        img = img.convert('RGBA')
        pixels = list(img.getdata())
        # 找非透明像素的平均颜色
        non_transparent = [p[:3] for p in pixels if p[3] > 128]
        if non_transparent:
            avg = tuple(sum(c)//len(non_transparent) for c in zip(*non_transparent))
            print(f'{f}: {img.size} avg={avg}')
    else:
        print(f'{f}: {img.size} mode={img.mode}')