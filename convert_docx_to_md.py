"""
将 docx 文件转换为 markdown 格式
支持：标题、段落、表格、列表（有序/无序）、文本格式（粗体/斜体）
"""

import sys
import os
from docx import Document
from docx.enum.style import WD_STYLE_TYPE


def get_paragraph_style_level(para):
    """判断段落是否为标题，返回标题级别 (1-9) 或 None"""
    if para.style and para.style.name:
        name = para.style.name.lower()
        if name.startswith('heading') or name.startswith('标题'):
            # 提取数字
            digits = ''
            for ch in name:
                if ch.isdigit():
                    digits += ch
            if digits:
                return int(digits)
            return 1  # 默认为 h1
    return None


def get_run_text(run):
    """提取 run 的文本，保留格式信息"""
    text = run.text
    if not text:
        return text
    # 粗体
    if run.bold:
        text = f"**{text}**"
    # 斜体
    if run.italic:
        text = f"*{text}*"
    # 下划线 (用 HTML 或 markdown 不支持，但我们可以用强调)
    return text


def process_paragraph(para):
    """处理段落，返回 markdown 文本"""
    # 检查是否为标题
    level = get_paragraph_style_level(para)
    if level is not None:
        text = para.text.strip()
        if text:
            return f"{'#' * level} {text}\n\n"
        return "\n"

    # 检查是否为列表项
    if para.style and para.style.name:
        style_name = para.style.name.lower()
        # 判断是否为列表
        is_list = False
        list_prefix = "- "

        if 'list' in style_name or 'enum' in style_name or '序号' in style_name:
            is_list = True
            # 判断是否为有序列表
            if 'number' in style_name or 'enum' in style_name:
                list_prefix = "1. "

        if is_list:
            text = para.text.strip()
            if text:
                return f"{list_prefix}{text}\n"
            return "\n"

    # 检查段落格式：如果段落有缩进或特殊格式
    text = para.text.strip()
    if not text:
        return "\n"

    # 处理段落内的格式 (遍历 runs)
    formatted_text = ""
    for run in para.runs:
        formatted_text += get_run_text(run)

    if formatted_text:
        return f"{formatted_text}\n\n"
    return f"{text}\n\n"


def get_cell_text(cell):
    """提取表格单元格的纯文本"""
    texts = []
    for para in cell.paragraphs:
        if para.text.strip():
            texts.append(para.text.strip())
    return ' '.join(texts) if texts else ''


def process_table(table):
    """处理表格，返回 markdown 表格文本"""
    rows = table.rows
    if not rows:
        return ""

    md_lines = []
    max_cols = max(len(row.cells) for row in rows)

    # 处理表头（第一行）
    header_cells = []
    for cell in rows[0].cells:
        header_cells.append(get_cell_text(cell))

    # 补齐列数
    while len(header_cells) < max_cols:
        header_cells.append('')

    md_lines.append('| ' + ' | '.join(header_cells) + ' |')
    md_lines.append('| ' + ' | '.join(['---'] * max_cols) + ' |')

    # 处理数据行
    for row in rows[1:]:
        row_cells = []
        for cell in row.cells:
            row_cells.append(get_cell_text(cell))
        while len(row_cells) < max_cols:
            row_cells.append('')
        md_lines.append('| ' + ' | '.join(row_cells) + ' |')

    return '\n'.join(md_lines) + '\n\n'


def convert_docx_to_markdown(docx_path, md_path):
    """将 docx 文件转换为 markdown 文件"""
    print(f"正在读取: {docx_path}")
    doc = Document(docx_path)

    md_parts = []

    # 遍历文档元素（按顺序处理段落和表格）
    for element in doc.element.body:
        from docx.oxml.ns import qn
        tag = element.tag

        if tag == qn('w:p'):
            # 段落 - 找到对应的 paragraph 对象
            para = None
            for p in doc.paragraphs:
                if p._element is element:
                    para = p
                    break
            if para:
                md_text = process_paragraph(para)
                if md_text.strip():
                    md_parts.append(md_text)

        elif tag == qn('w:tbl'):
            # 表格 - 找到对应的 table 对象
            table = None
            for t in doc.tables:
                if t._element is element:
                    table = t
                    break
            if table:
                md_parts.append(process_table(table))

    md_content = ''.join(md_parts)

    with open(md_path, 'w', encoding='utf-8') as f:
        f.write(md_content)

    print(f"已保存: {md_path}")
    print(f"文件大小: {os.path.getsize(md_path)} 字节")


def convert_simple(docx_path, md_path):
    """简化版转换 - 直接按文档顺序处理"""
    doc = Document(docx_path)
    md_parts = []

    # 先收集所有元素的顺序
    from docx.oxml.ns import qn
    body = doc.element.body
    elements = []
    for child in body:
        tag = child.tag
        if tag == qn('w:p'):
            elements.append(('p', child))
        elif tag == qn('w:tbl'):
            elements.append(('tbl', child))

    para_index = 0
    table_index = 0

    for elem_type, elem in elements:
        if elem_type == 'p':
            para = doc.paragraphs[para_index]
            para_index += 1

            level = get_paragraph_style_level(para)
            if level is not None and para.text.strip():
                md_parts.append(f"{'#' * level} {para.text.strip()}\n\n")
                continue

            # 检测列表
            style_name = para.style.name.lower() if para.style and para.style.name else ''
            if 'list' in style_name:
                text = para.text.strip()
                if text:
                    md_parts.append(f"- {text}\n")
                continue

            text = para.text.strip()
            if text:
                # 检查是否是编号列表（以数字开头）
                if text and text[0].isdigit() and '. ' in text[:4]:
                    md_parts.append(f"{text}\n")
                else:
                    md_parts.append(f"{text}\n\n")
            else:
                md_parts.append("\n")

        elif elem_type == 'tbl':
            table = doc.tables[table_index]
            table_index += 1

            rows = table.rows
            if rows:
                max_cols = max(len(row.cells) for row in rows)
                # 表头
                header = [cell.text.strip() for cell in rows[0].cells]
                while len(header) < max_cols:
                    header.append('')
                md_parts.append('| ' + ' | '.join(header) + ' |\n')
                md_parts.append('| ' + ' | '.join(['---'] * max_cols) + ' |\n')
                # 数据行
                for row in rows[1:]:
                    cells = [cell.text.strip() for cell in row.cells]
                    while len(cells) < max_cols:
                        cells.append('')
                    md_parts.append('| ' + ' | '.join(cells) + ' |\n')
                md_parts.append('\n')

    md_content = ''.join(md_parts)

    with open(md_path, 'w', encoding='utf-8') as f:
        f.write(md_content)

    print(f"已保存: {md_path}")
    print(f"文件大小: {os.path.getsize(md_path)} 字节")


if __name__ == '__main__':
    if len(sys.argv) < 2:
        print("用法: python convert_docx_to_md.py <docx文件路径1> [docx文件路径2 ...]")
        sys.exit(1)

    for docx_path in sys.argv[1:]:
        if not os.path.exists(docx_path):
            print(f"错误: 文件不存在 - {docx_path}")
            continue

        base = os.path.splitext(docx_path)[0]
        md_path = base + '.md'

        try:
            convert_simple(docx_path, md_path)
        except Exception as e:
            print(f"转换失败 {docx_path}: {e}")
            import traceback
            traceback.print_exc()