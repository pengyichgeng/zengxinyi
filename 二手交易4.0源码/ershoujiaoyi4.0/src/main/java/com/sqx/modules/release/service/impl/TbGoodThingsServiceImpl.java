package com.sqx.modules.release.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.release.dao.TbGoodThingsDao;
import com.sqx.modules.release.entity.TbGoodThings;
import com.sqx.modules.release.service.TbGoodThingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
* @author Admin
* @description 针对表【tb_good_things(分享好物表)】的数据库操作Service实现
* @createDate 2024-07-09 10:02:30
*/
@Service
public class TbGoodThingsServiceImpl extends ServiceImpl<TbGoodThingsDao, TbGoodThings>
    implements TbGoodThingsService {

    @Autowired
    private UserDao userDao;
    @Override
    public Result savaGoodThings(TbGoodThings tbGoodThings) {
        UserEntity user = userDao.selectById(tbGoodThings.getUserId());
        if (user == null){
            return Result.error("该用户信息不存在,请重新登录");
        }
        tbGoodThings.setCreateTime(new Date());
        return Result.upStatus(baseMapper.insert(tbGoodThings));
    }

    @Override
    public Result updateGoodThings(TbGoodThings tbGoodThings) {
        UserEntity user = userDao.selectById(tbGoodThings.getUserId());
        if (user == null){
            return Result.error("该用户信息不存在,请重新登录");
        }
        TbGoodThings goods = baseMapper.selectById(tbGoodThings.getId());
        if (goods == null){
            return Result.error("该分享信息不存在");
        }
        return Result.upStatus(baseMapper.updateById(tbGoodThings));
    }

    @Override
    public Result deleteGoodThings(Long userId,Long id) {
        UserEntity user = userDao.selectById(userId);
        if (user == null){
            return Result.error("该用户信息不存在,请重新登录");
        }
        TbGoodThings goods = baseMapper.selectById(id);
        if (goods == null){
            return Result.error("该分享信息不存在");
        }
        return Result.upStatus(baseMapper.deleteById(id));
    }

    @Override
    public Result getGoodThingsById(Long id) {
        TbGoodThings goods = baseMapper.selectById(id);
        if (goods == null){
            return Result.error("该分享信息不存在");
        }
        return Result.success().put("data",goods);
    }

    @Override
    public Result getGoodThingsList(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<TbGoodThings> list = baseMapper.selectList(new QueryWrapper<TbGoodThings>().orderByDesc("create_time"));
        return Result.success().put("data",new PageInfo<>(list));
    }
}




