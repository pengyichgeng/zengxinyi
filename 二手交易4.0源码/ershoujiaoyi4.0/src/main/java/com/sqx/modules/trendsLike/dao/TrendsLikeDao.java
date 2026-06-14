package com.sqx.modules.trendsLike.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.trends.vo.TrendsVo;
import com.sqx.modules.trendsLike.entity.TrendsLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 动态点赞 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-27
 */
@Mapper
public interface TrendsLikeDao extends BaseMapper<TrendsLike> {


    IPage<TrendsLike> getLikeMyList(@Param("pages") Page<TrendsLike> pages, @Param("userId") Long userId);

}
