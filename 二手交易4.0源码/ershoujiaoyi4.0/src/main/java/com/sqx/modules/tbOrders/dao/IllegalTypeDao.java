package com.sqx.modules.tbOrders.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.tbOrders.entity.IllegalType;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IllegalTypeDao extends BaseMapper<IllegalType> {
    IPage<IllegalType> selectPageByLanguageType(Page<IllegalType> pages, IllegalType illegalType);

}
