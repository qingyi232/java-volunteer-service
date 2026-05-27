package com.volunteer.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.volunteer.entity.CheckIn;
import com.volunteer.entity.Registration;
import com.volunteer.mapper.CheckInMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class CheckInService extends ServiceImpl<CheckInMapper, CheckIn> {
    @Autowired
    private RegistrationService registrationService;
    
    public void checkIn(Long userId, Long activityId) {
        LambdaQueryWrapper<Registration> regWrapper = new LambdaQueryWrapper<>();
        regWrapper.eq(Registration::getUserId, userId)
                  .eq(Registration::getActivityId, activityId);
        Registration registration = registrationService.getOne(regWrapper);
        
        if (registration == null) {
            throw new RuntimeException("您未报名该活动");
        }
        
        LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckIn::getUserId, userId)
               .eq(CheckIn::getActivityId, activityId);
        CheckIn existCheckIn = this.getOne(wrapper);
        
        if (existCheckIn != null) {
            throw new RuntimeException("您已签到");
        }
        
        CheckIn checkIn = new CheckIn();
        checkIn.setUserId(userId);
        checkIn.setActivityId(activityId);
        checkIn.setCheckInTime(LocalDateTime.now());
        checkIn.setStatus("checked");
        this.save(checkIn);
    }
    
    public Page<CheckIn> getCheckInPage(Integer pageNum, Integer pageSize, Long userId, Long activityId) {
        Page<CheckIn> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
        
        if (userId != null) {
            wrapper.eq(CheckIn::getUserId, userId);
        }
        if (activityId != null) {
            wrapper.eq(CheckIn::getActivityId, activityId);
        }
        
        wrapper.orderByDesc(CheckIn::getCheckInTime);
        return this.page(page, wrapper);
    }
}
