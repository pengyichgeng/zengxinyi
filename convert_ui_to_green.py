# 下载服务器UI图片并转为绿色色调
# 使用方法: python convert_ui_to_green.py

import urllib.request
import os
from PIL import Image
import io
import math
import sys
sys.stdout.reconfigure(encoding='utf-8')

# 创建目录
BASE_DIR = "d:/外包/二手交易4.0源码/uniapp-ershou/static/theme-green"
os.makedirs(BASE_DIR, exist_ok=True)

# 所有需要下载的图片
images = [
    # 金刚区图标 (9个)
    ("https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/04/a9552ca81b40ce5acaa586531faedfda.png", "category_shouji.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/0a8dde6274cb9dffd600e27afd95406d.png", "category_fushi.png"),
    ("https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/04/e23a63957e194404d0ebd1a50f49fb67.png", "category_shenghuo.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/5706823a5b2e68abc5e6f27d33f0c9df.png", "category_chongwu.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/5532ae4ba78f8e7c034f0631cd4c4763.png", "category_xiuxian.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/359d405fe35b44d7bba40fc0bb634e75.png", "category_canyin.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/b111d785c4e2b1f91ac98ea3d111e68d.png", "category_meizhuang.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/410eccca82983af15a61e968d96f8a6c.png", "category_zufang.png"),
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/d8521ae98fc1d5dbaf12a06f093f6995.png", "category_quanbu.png"),
    # Blocks横幅 (2个)
    ("https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/30d590230ba670758a5fb568a90bcfe0.png", "banner_blocks_1.png"),
    ("https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f20782be26ba247a1db8a5d17fa04ac5.png", "banner_blocks_2.png"),
    # Banner轮播 (2个)
    ("https://tcxx.xianmaxiong.com/file/uploadPath/2024/11/01/f38731ac90438415dda23d291b822f4d.png", "banner_carousel_1.png"),
    ("https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/20/2d2528a73728f0172975cc58e50db1fe.jpg", "banner_carousel_2.jpg"),
]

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
            h = ((g - b) / d + (g < b and 6 or 0)) / 6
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
    return (
        int(hue2rgb(p, q, h + 1/3) * 255),
        int(hue2rgb(p, q, h) * 255),
        int(hue2rgb(p, q, h - 1/3) * 255)
    )

def shift_yellow_to_green(pixel, is_rgba=False):
    """将黄色/金色像素转为青绿色"""
    if is_rgba and pixel[3] == 0:
        return pixel  # 透明像素不变
    
    r, g, b = pixel[0], pixel[1], pixel[2]
    h, s, l = rgb_to_hsl(r, g, b)
    
    # 检测黄色/金色范围 (hue 在 0.08-0.18 之间)
    # 同时过滤掉纯白、纯黑、灰色
    if 0.06 < h < 0.20 and s > 0.15 and l > 0.15 and l < 0.92:
        # 将色相转到青绿色 (hue ≈ 0.40-0.50)
        h = h + 0.28  # 黄→青绿偏移量
        if h > 1.0:
            h -= 1.0
        # 稍微提高饱和度使颜色更鲜艳
        s = min(s * 1.2, 1.0)
        nr, ng, nb = hsl_to_rgb(h, s, l)
        if is_rgba:
            return (nr, ng, nb, pixel[3])
        return (nr, ng, nb)
    
    # 非黄色像素保持不变
    return pixel

def process_image(url, filename):
    print(f"下载中: {filename}")
    try:
        # 下载图片
        req = urllib.request.Request(url, headers={
            'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36'
        })
        with urllib.request.urlopen(req, timeout=30) as response:
            img_data = response.read()
        
        # 打开图片
        img = Image.open(io.BytesIO(img_data))
        print(f"  尺寸: {img.size}, 模式: {img.mode}")
        
        # 转换颜色
        is_rgba = img.mode == 'RGBA'
        if img.mode != 'RGBA':
            img = img.convert('RGBA')
            is_rgba = True
        
        pixels = img.load()
        width, height = img.size
        
        for y in range(height):
            for x in range(width):
                pixels[x, y] = shift_yellow_to_green(pixels[x, y], is_rgba)
        
        # 保存
        save_path = os.path.join(BASE_DIR, filename)
        if filename.endswith('.jpg'):
            img = img.convert('RGB')
            img.save(save_path, quality=95)
        else:
            img.save(save_path, optimize=True)
        
        print(f"  已保存: {save_path}")
        return True
    except Exception as e:
        print(f"  失败: {e}")
        return False

if __name__ == "__main__":
    print("=" * 60)
    print("开始下载并转换UI图片为绿色调")
    print("=" * 60)
    
    success = 0
    for url, filename in images:
        if process_image(url, filename):
            success += 1
    
    print("=" * 60)
    print(f"完成! {success}/{len(images)} 张图片已处理")
    print(f"保存位置: {BASE_DIR}")