package com.sqx.modules.release.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.release.entity.TbGoodThings;

public interface TbGoodThingsService extends IService<TbGoodThings> {

    /**
     * 发布分享好物
     * @param tbGoodThings
     * @return
     */
    Result savaGoodThings(TbGoodThings tbGoodThings);

    /**
     * 修改分享好物
     * @param tbGoodThings
     * @return
     */
    Result updateGoodThings(TbGoodThings tbGoodThings);

    /**
     * 删除分享好物
     * @param id
     * @return
     */
    Result deleteGoodThings(Long userId,Long id);

    /**
     * 查看分享好物详情
     * @param id
     * @return
     */
    Result getGoodThingsById(Long id);

    /**
     * 查看分享好物列表
     * @param pageNum
     * @param pageSize
     * @return
     */
    Result getGoodThingsList(Integer pageNum, Integer pageSize);
}
