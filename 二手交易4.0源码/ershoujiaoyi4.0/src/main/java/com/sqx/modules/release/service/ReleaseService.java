package com.sqx.modules.release.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.release.entity.TbReleaseUnused;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/8 15:18
 */
public interface ReleaseService extends IService<TbReleaseUnused> {

    /**
     * 发布闲置物品
     * @param tbReleaseUnused
     * @return
     */
    Result saveRelease(TbReleaseUnused tbReleaseUnused);

    /**
     * 修改闲置物品
     * @param tbReleaseUnused
     * @return
     */
    Result updateRelease(TbReleaseUnused tbReleaseUnused);

    /**
     * 删除闲置物品
     * @param userId
     * @param id
     * @return
     */
    Result deleteRelease(Long userId,Long id);

    /**
     * 获取闲置物品详情
     * @param id
     * @return
     */
    Result getReleaseById(Long id);

    Result getReleaseList(Integer pageNum, Integer pageSize);

    Result selectBrandByName(String brandName);
}
