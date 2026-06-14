package com.sqx.modules.sign.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.sign.entity.TbSignin;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/5 10:31
 */
public interface TbSignInService extends IService<TbSignin> {

    /**
     * 用户签到
     * @param tbSignIn
     * @return
     */
    Result signIn(TbSignin tbSignIn);

    /**
     * 获取用户签到列表
     * @param userId
     * @return
     */
    Result getSignInList(Long userId);

    /**
     * 获取金币明细列表
     * @param pageNum
     * @param pageSize
     * @param userId
     * @return
     */
    Result getListByRecords(Integer pageNum,Integer pageSize,Long userId);

    /**
     * 获取签到对应的金币数量表
     * @return
     */
    Result getSignInRewards();
}
