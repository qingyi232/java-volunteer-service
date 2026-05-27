package com.volunteer.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.volunteer.common.Result;
import com.volunteer.entity.Activity;
import com.volunteer.entity.CheckIn;
import com.volunteer.entity.Registration;
import com.volunteer.entity.User;
import com.volunteer.service.ActivityService;
import com.volunteer.service.CheckInService;
import com.volunteer.service.RegistrationService;
import com.volunteer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {
    @Autowired
    private CheckInService checkInService;
    
    @Autowired
    private ActivityService activityService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RegistrationService registrationService;
    
    @GetMapping("/hours")
    public Result<Map<String, Object>> getVolunteerHours(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        
        LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckIn::getUserId, userId);
        List<CheckIn> checkIns = checkInService.list(wrapper);
        
        double totalHours = 0.0;
        for (CheckIn checkIn : checkIns) {
            Activity activity = activityService.getById(checkIn.getActivityId());
            if (activity != null && activity.getHours() != null) {
                totalHours += activity.getHours();
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("totalHours", totalHours);
        result.put("activityCount", checkIns.size());
        
        return Result.success(result);
    }
    
    @GetMapping("/ranking")
    public Result<List<Map<String, Object>>> getVolunteerRanking() {
        List<User> users = userService.list(new LambdaQueryWrapper<User>().eq(User::getRole, "volunteer"));
        
        List<Map<String, Object>> ranking = new ArrayList<>();
        
        for (User user : users) {
            LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(CheckIn::getUserId, user.getId());
            List<CheckIn> checkIns = checkInService.list(wrapper);
            
            double totalHours = 0.0;
            for (CheckIn checkIn : checkIns) {
                Activity activity = activityService.getById(checkIn.getActivityId());
                if (activity != null && activity.getHours() != null) {
                    totalHours += activity.getHours();
                }
            }
            
            Map<String, Object> item = new HashMap<>();
            item.put("userId", user.getId());
            item.put("name", user.getName());
            item.put("totalHours", totalHours);
            item.put("activityCount", checkIns.size());
            ranking.add(item);
        }
        
        ranking.sort((a, b) -> Double.compare((Double) b.get("totalHours"), (Double) a.get("totalHours")));
        
        for (int i = 0; i < ranking.size(); i++) {
            ranking.get(i).put("rank", i + 1);
        }
        
        return Result.success(ranking);
    }
    
    @GetMapping("/certificate")
    public Result<Map<String, Object>> getCertificate(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        User user = userService.getById(userId);
        
        LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CheckIn::getUserId, userId);
        List<CheckIn> checkIns = checkInService.list(wrapper);
        
        double totalHours = 0.0;
        List<String> activities = new ArrayList<>();
        
        for (CheckIn checkIn : checkIns) {
            Activity activity = activityService.getById(checkIn.getActivityId());
            if (activity != null) {
                if (activity.getHours() != null) {
                    totalHours += activity.getHours();
                }
                activities.add(activity.getTitle());
            }
        }
        
        Map<String, Object> certificate = new HashMap<>();
        certificate.put("name", user.getName());
        certificate.put("totalHours", totalHours);
        certificate.put("activityCount", checkIns.size());
        certificate.put("activities", activities);
        certificate.put("issueDate", new Date());
        
        return Result.success(certificate);
    }
    
    @GetMapping("/overview")
    public Result<Map<String, Object>> getOverview() {
        Map<String, Object> overview = new HashMap<>();
        
        // 统计用户数（只统计志愿者）
        long userCount = userService.count(new LambdaQueryWrapper<User>().eq(User::getRole, "volunteer"));
        overview.put("userCount", userCount);
        
        // 统计活动数
        long activityCount = activityService.count();
        overview.put("activityCount", activityCount);
        
        // 统计报名数
        long registrationCount = registrationService.count();
        overview.put("registrationCount", registrationCount);
        
        // 统计签到数
        long checkInCount = checkInService.count();
        overview.put("checkInCount", checkInCount);
        
        return Result.success(overview);
    }
}
