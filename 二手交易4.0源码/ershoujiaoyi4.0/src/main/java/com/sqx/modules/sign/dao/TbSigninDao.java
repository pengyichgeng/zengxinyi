package com.sqx.modules.sign.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.sign.entity.TbSignin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author Admin
* @description 针对表【tb_signin(用户签到表)】的数据库操作Mapper
* @createDate 2024-07-05 10:17:14
* @Entity generator.domain.TbSignin
*/
@Mapper
public interface TbSigninDao extends BaseMapper<TbSignin> {

    TbSignin selectByUserId(@Param("userId") Long userId, @Param("taskId") Long taskId);
}




