package com.sqx.modules.sign.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.sign.entity.TbSigninReward;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/9/30 11:23
 */
public interface TbSigninRewardService extends IService<TbSigninReward> {

    Result addSignInReward(TbSigninReward tbSignInReward);

    Result deleteSignInReward(Long id);

    Result selectSignInRewardById(Long id);

    IPage<TbSigninReward> selectSignInRewardList(Integer page, Integer limit, TbSigninReward tbSignInReward);

}
