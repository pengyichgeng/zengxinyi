package com.sqx.modules.goodsType.service;

import com.sqx.modules.goodsType.entity.GoodsType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品分类 服务类
 * @author wuChang
 * @since 2024-05-30
 */

public interface GoodsTypeService extends IService<GoodsType> {
    /**
     * 新增或修改商品分类
     */
    Result saveGoodsType (GoodsType goodsType);

    /**
     * 获取改商品分类列表
     */
    IPage<GoodsType> getGoodsTypeList(Integer page, Integer limit, GoodsType goodsType);

    List<GoodsType> getAppGoodsTypeList(Long labelId,String typeName);
    List<GoodsType> getAppGoodsTypeListByName(Long labelId,String typeName,Long userId);

    IPage<GoodsType> getGoodsTypeListByParentId(Integer page, Integer limit);

    IPage<GoodsType> getGoodsTypeListByChild(Integer page, Integer limit, Long typeId);
}
