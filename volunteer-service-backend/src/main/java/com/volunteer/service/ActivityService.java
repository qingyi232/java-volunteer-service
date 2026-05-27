package com.volunteer.service;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.volunteer.entity.Activity;
import com.volunteer.mapper.ActivityMapper;
import org.springframework.stereotype.Service;

@Service
public class ActivityService extends ServiceImpl<ActivityMapper, Activity> {
    
    public Page<Activity> getActivityPage(Integer pageNum, Integer pageSize, String title, String status) {
        Page<Activity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Activity> wrapper = new LambdaQueryWrapper<>();
        
        if (StrUtil.isNotBlank(title)) {
            wrapper.like(Activity::getTitle, title);
        }
        if (StrUtil.isNotBlank(status)) {
            wrapper.eq(Activity::getStatus, status);
        }
        
        wrapper.orderByDesc(Activity::getCreateTime);
        return this.page(page, wrapper);
    }
}
