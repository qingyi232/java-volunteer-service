package com.volunteer.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.volunteer.entity.Activity;
import com.volunteer.entity.Registration;
import com.volunteer.mapper.RegistrationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService extends ServiceImpl<RegistrationMapper, Registration> {
    @Autowired
    private ActivityService activityService;
    
    @Transactional
    public void register(Long userId, Long activityId) {
        LambdaQueryWrapper<Registration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Registration::getUserId, userId)
               .eq(Registration::getActivityId, activityId);
        Registration existReg = this.getOne(wrapper);
        
        if (existReg != null) {
            throw new RuntimeException("您已报名该活动");
        }
        
        Activity activity = activityService.getById(activityId);
        if (activity == null) {
            throw new RuntimeException("活动不存在");
        }
        
        if (activity.getCurrentParticipants() >= activity.getMaxParticipants()) {
            throw new RuntimeException("活动人数已满");
        }
        
        Registration registration = new Registration();
        registration.setUserId(userId);
        registration.setActivityId(activityId);
        registration.setStatus("pending");
        this.save(registration);
        
        activity.setCurrentParticipants(activity.getCurrentParticipants() + 1);
        activityService.updateById(activity);
    }
    
    @Transactional
    public void cancelRegistration(Long userId, Long activityId) {
        LambdaQueryWrapper<Registration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Registration::getUserId, userId)
               .eq(Registration::getActivityId, activityId);
        Registration registration = this.getOne(wrapper);
        
        if (registration == null) {
            throw new RuntimeException("未找到报名记录");
        }
        
        this.removeById(registration.getId());
        
        Activity activity = activityService.getById(activityId);
        if (activity != null && activity.getCurrentParticipants() > 0) {
            activity.setCurrentParticipants(activity.getCurrentParticipants() - 1);
            activityService.updateById(activity);
        }
    }
    
    public Page<Registration> getRegistrationPage(Integer pageNum, Integer pageSize, Long userId, Long activityId) {
        Page<Registration> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Registration> wrapper = new LambdaQueryWrapper<>();
        
        if (userId != null) {
            wrapper.eq(Registration::getUserId, userId);
        }
        if (activityId != null) {
            wrapper.eq(Registration::getActivityId, activityId);
        }
        
        wrapper.orderByDesc(Registration::getCreateTime);
        return this.page(page, wrapper);
    }
}
