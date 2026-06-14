#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
全局换色脚本：将二手交易App的黄色主题替换为青绿色主题
主色 #2ECC71 系列
"""
import os
import re

# 项目目录
PROJECT_DIR = r"D:\外包\二手交易4.0源码\uniapp-ershou"
EXCLUDE_DIRS = ['uni_modules', 'node_modules', '.git']

# 颜色映射表
COLOR_MAP = {
    '#FCE71A': '#2ECC71',   # 主黄色 → 主青绿
    '#fce71a': '#2ecc71',
    '#FFF3BF': '#A8E6CF',   # 浅黄背景 → 浅青绿
    '#fff3bf': '#a8e6cf',
    '#FFE60F': '#27AE60',   # 亮黄 → 亮青绿
    '#ffe60f': '#27ae60',
    '#f49902': '#1ABC9C',   # 橙色 → 青色强调
    '#F49902': '#1ABC9C',
    '#f9ae3d': '#1ABC9C',   # 橙黄 → 青色强调
    '#F9AE3D': '#1ABC9C',
}

def should_exclude(dirpath):
    """检查是否应该排除该目录"""
    relpath = os.path.relpath(dirpath, PROJECT_DIR)
    parts = relpath.split(os.sep)
    return any(excl in parts for excl in EXCLUDE_DIRS)

def replace_colors_in_file(filepath):
    """在单个文件中替换颜色值"""
    try:
        with open(filepath, 'r', encoding='utf-8') as f:
            content = f.read()
        
        new_content = content
        for old_color, new_color in COLOR_MAP.items():
            if old_color in new_content:
                new_content = new_content.replace(old_color, new_color)
        
        if new_content != content:
            with open(filepath, 'w', encoding='utf-8') as f:
                f.write(new_content)
            # 统计替换数量
            count = sum(content.count(c) for c in COLOR_MAP.keys())
            changes = sum(1 for c in COLOR_MAP.keys() if c in content)
            return True, changes
        return False, 0
    except Exception as e:
        print(f"  错误: {filepath} - {e}")
        return False, 0

def main():
    stats = {'total_files': 0, 'changed_files': 0, 'total_replacements': 0}
    
    for root, dirs, files in os.walk(PROJECT_DIR):
        # 排除目录
        dirs[:] = [d for d in dirs if d not in EXCLUDE_DIRS]
        
        if should_exclude(root):
            continue
        
        for file in files:
            if file.endswith(('.vue', '.css', '.scss', '.js', '.json', '.html')):
                filepath = os.path.join(root, file)
                stats['total_files'] += 1
                changed, count = replace_colors_in_file(filepath)
                if changed:
                    stats['changed_files'] += 1
                    stats['total_replacements'] += count
                    relpath = os.path.relpath(filepath, PROJECT_DIR)
                    print(f"  [OK] {relpath}")
    
    print(f"\n{'='*50}")
    print(f"扫描文件数: {stats['total_files']}")
    print(f"修改文件数: {stats['changed_files']}")
    print(f"替换次数:   {stats['total_replacements']}")
    print(f"{'='*50}")

if __name__ == '__main__':
    print("开始全局换色: 黄色 → 青绿色(#2ECC71系列)")
    print("="*50)
    main()
    print("换色完成!")