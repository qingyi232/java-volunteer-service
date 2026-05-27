package com.volunteer.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.volunteer.common.Result;
import com.volunteer.entity.Activity;
import com.volunteer.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {
    @Autowired
    private ActivityService activityService;
    
    @GetMapping("/page")
    public Result<Page<Activity>> getActivityPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status) {
        Page<Activity> page = activityService.getActivityPage(pageNum, pageSize, title, status);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<Activity> getActivity(@PathVariable Long id) {
        Activity activity = activityService.getById(id);
        return Result.success(activity);
    }
    
    @PostMapping
    public Result<String> addActivity(@RequestBody Activity activity) {
        activity.setCurrentParticipants(0);
        activityService.save(activity);
        return Result.success();
    }
    
    @PutMapping
    public Result<String> updateActivity(@RequestBody Activity activity) {
        activityService.updateById(activity);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<String> deleteActivity(@PathVariable Long id) {
        activityService.removeById(id);
        return Result.success();
    }
}
