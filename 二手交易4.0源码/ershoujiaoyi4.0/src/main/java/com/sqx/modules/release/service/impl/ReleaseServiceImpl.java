package com.sqx.modules.release.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.brand.dao.BrandDao;
import com.sqx.modules.brand.entity.Brand;
import com.sqx.modules.labelType.dao.LabelTypeDao;
import com.sqx.modules.labelType.entity.LabelType;
import com.sqx.modules.labelType.entity.vo.LabelTypeVO;
import com.sqx.modules.release.dao.TbReleaseUnusedDao;
import com.sqx.modules.release.entity.TbReleaseUnused;
import com.sqx.modules.release.service.ReleaseService;
import com.sqx.modules.sign.dao.GoldRecordsDao;
import com.sqx.modules.sign.entity.GoldRecords;
import com.sqx.modules.task.dao.TbDailyTasksDao;
import com.sqx.modules.task.dao.TbUserTaskDao;
import com.sqx.modules.task.entity.TbDailyTasks;
import com.sqx.modules.task.entity.TbUserTask;
import com.sqx.modules.utils.IdentityCardUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/8 15:19
 */
@Service
public class ReleaseServiceImpl extends ServiceImpl<TbReleaseUnusedDao, TbReleaseUnused> implements ReleaseService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private TbUserTaskDao tbUserTaskDao;

    @Autowired
    private TbDailyTasksDao tbDailyTasksDao;

    @Autowired
    private GoldRecordsDao goldRecordsDao;
    @Autowired
    private BrandDao brandDao;
    @Autowired
    private LabelTypeDao labelTypeDao;

    @Override
    public Result saveRelease(TbReleaseUnused tbReleaseUnused) {
        UserEntity userEntity = userDao.selectById(tbReleaseUnused.getUserId());
        if (userEntity == null) {
            return Result.error("该用户信息不存在,请重新登录");
        }
//        LocalDate startTime = LocalDate.now();
//        if (tbReleaseUnused.getTaskId() != null) {
//            int count = tbUserTaskDao.selectCount(new QueryWrapper<>(tbUserTaskDao.selectByCreateTime(tbReleaseUnused.getUserId(),
//                    startTime,tbReleaseUnused.getTaskId())));
//            if (count > 0){
//                return Result.error("该用户今天已经完成过该任务");
//            }else {
//                TbUserTask task = new TbUserTask();
//                task.setUserId(tbReleaseUnused.getUserId());
//                task.setTaskId(tbReleaseUnused.getTaskId());
//                task.setState(1);
//                task.setCreateTime(new Date());
//                tbUserTaskDao.insert(task);
//                GoldRecords goldRecords = new GoldRecords();
//                goldRecords.setUserId(tbReleaseUnused.getUserId());
//                goldRecords.setGoldChange(1);
//                goldRecords.setRemark("发布闲置物品奖励");
//                goldRecords.setCreateTime(new Date());
//                goldRecords.setRelatedId(tbReleaseUnused.getId());
//                TbDailyTasks tbDailyTasks = tbDailyTasksDao.selectById(tbReleaseUnused.getTaskId());
//                goldRecords.setGoldCoins(tbDailyTasks.getSpecies());
//                goldRecordsDao.insert(goldRecords);
//                userEntity.setTotalGold(userEntity.getTotalGold() + tbDailyTasks.getSpecies());
//                userDao.updateById(userEntity);
//            }
//        }
        tbReleaseUnused.setIsGround(0);
        tbReleaseUnused.setCreateTime(new Date());
        return Result.upStatus(baseMapper.insert(tbReleaseUnused));
    }

    @Override
    public Result updateRelease(TbReleaseUnused tbReleaseUnused) {
        UserEntity user = userDao.selectById(tbReleaseUnused.getUserId());
        if (user == null) {
            return Result.error("该用户信息不存在,请重新登录");
        }
        if (tbReleaseUnused.getId() != null) {
            TbReleaseUnused release = baseMapper.selectById(tbReleaseUnused.getId());
            if (release == null) {
                return Result.error("发布闲置信息不存在");
            }
        }
        return Result.upStatus(baseMapper.updateById(tbReleaseUnused));
    }

    @Override
    public Result deleteRelease(Long userId, Long id) {
        UserEntity user = userDao.selectById(userId);
        if (user == null) {
            return Result.error("该用户信息不存在,请重新登录");
        }
        TbReleaseUnused release = baseMapper.selectById(id);
        if (release == null) {
            return Result.error("发布闲置信息不存在");
        }
        return Result.upStatus(baseMapper.deleteById(id));
    }

    @Override
    public Result getReleaseById(Long id) {
        TbReleaseUnused release = baseMapper.selectById(id);
        if (release == null) {
            return Result.error("发布闲置信息不存在");
        }
        return Result.success().put("data", release);
    }

    @Override
    public Result getReleaseList(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<TbReleaseUnused> release = baseMapper.selectList(new QueryWrapper<TbReleaseUnused>().orderByDesc("create_time"));
        return Result.success().put("data", new PageInfo<>(release));
    }

    @Override
    public Result selectBrandByName(String brandName) {
        List<LabelTypeVO> brandList = brandDao.selectListByBrandName(brandName);
        if (brandList.isEmpty()) {
            return Result.success().put("data", Collections.emptyList());
        }

        // 收集所有的标签ID
        Set<Long> labelIds = brandList.stream()
                .map(LabelTypeVO::getLabelId)
                .collect(Collectors.toSet());
        List<Brand> allBrands = brandDao.selectList(new QueryWrapper<Brand>().in("label_id", labelIds));

        // 创建一个Map来存储品牌信息，以便快速查找
        Map<Long, List<Brand>> brandsByLabelId = allBrands.stream()
                .collect(Collectors.groupingBy(Brand::getLabelId));
        for (LabelTypeVO labelType : brandList) {
            Long labelId = labelType.getLabelId();
            labelType.setBrandList(brandsByLabelId.getOrDefault(labelId, Collections.emptyList()));
        }
        return Result.success().put("data",brandList);
    }
}
