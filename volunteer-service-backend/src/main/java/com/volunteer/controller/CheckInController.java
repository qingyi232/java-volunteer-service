package com.volunteer.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.volunteer.common.Result;
import com.volunteer.entity.CheckIn;
import com.volunteer.service.CheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/checkin")
public class CheckInController {
    @Autowired
    private CheckInService checkInService;
    
    @PostMapping
    public Result<String> checkIn(@RequestBody CheckIn checkIn, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            checkInService.checkIn(userId, checkIn.getActivityId());
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @GetMapping("/page")
    public Result<Page<CheckIn>> getCheckInPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long activityId) {
        Page<CheckIn> page = checkInService.getCheckInPage(pageNum, pageSize, userId, activityId);
        return Result.success(page);
    }
    
    @GetMapping("/my")
    public Result<Page<CheckIn>> getMyCheckIns(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Page<CheckIn> page = checkInService.getCheckInPage(pageNum, pageSize, userId, null);
        return Result.success(page);
    }
}
