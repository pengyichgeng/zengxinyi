package com.sqx.modules.goodsMessage.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.goodsMessage.entity.GoodsMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 商品留言 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-06-03
 */
@Mapper
public interface GoodsMessageDao extends BaseMapper<GoodsMessage> {

    IPage<GoodsMessage> getGoodsMessageList(@Param("pages") Page<GoodsMessage> pages,
                                            @Param("goodsMessage") GoodsMessage goodsMessage);

    List<GoodsMessage> getReplyGoodsMessageList(@Param("goodsMessage")GoodsMessage goodsMessage);

    IPage<GoodsMessage> getAdminGoodsMessageList(Page<GoodsMessage> pages, GoodsMessage goodsMessage);
}
