package com.sqx.modules.labelType.service;

import com.sqx.modules.labelType.entity.LabelType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 分类标签 服务类
 * @author wuChang
 * @since 2024-05-29
 */

public interface LabelTypeService extends IService<LabelType> {
    /**
     * 新增或修改分类标签
     */
    Result saveLabelType (LabelType labelType);

    /**
     * 获取改分类标签列表
     */
    IPage<LabelType> getLabelTypeList(Integer page, Integer limit, LabelType labelType);

    IPage<LabelType> getLabelTypeList1(Integer page, Integer limit, LabelType labelType);
}
