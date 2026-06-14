package com.sqx.modules.task.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.task.entity.TbDailyTasks;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_daily_tasks(每日任务表)】的数据库操作Mapper
* @createDate 2024-07-22 10:56:35
* @Entity generator.domain.TbDailyTasks
*/
@Mapper
public interface TbDailyTasksDao extends BaseMapper<TbDailyTasks> {

    List<TbDailyTasks> findAllDailyTasks();

}




