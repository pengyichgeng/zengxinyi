package com.sqx.modules.recovery.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.recovery.entity.GoodsRecoveryUser;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Admin
* @description 针对表【goods_recovery_user(用户和二手物品回收估价关联表)】的数据库操作Mapper
* @createDate 2024-06-28 15:03:50
* @Entity generator.domain.GoodsRecoveryUser
*/
@Mapper
public interface GoodsRecoveryUserDao extends BaseMapper<GoodsRecoveryUser> {

}




