package com.sqx.modules.sign.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.sign.entity.GoldRecords;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author Admin
* @description 针对表【gold_records(金币记录表)】的数据库操作Mapper
* @createDate 2024-07-05 10:18:13
* @Entity generator.domain.GoldRecords
*/
@Mapper
public interface GoldRecordsDao extends BaseMapper<GoldRecords> {

    Page<GoldRecords> selectPageByAllList(@Param("pages") Page<GoldRecords> pages,
                                          @Param("goldRecords") GoldRecords goldRecords);

}




