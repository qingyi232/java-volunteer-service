package com.volunteer.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.volunteer.common.Result;
import com.volunteer.entity.Registration;
import com.volunteer.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {
    @Autowired
    private RegistrationService registrationService;
    
    @PostMapping("/register")
    public Result<String> register(@RequestBody Registration registration, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            registrationService.register(userId, registration.getActivityId());
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @DeleteMapping("/cancel/{activityId}")
    public Result<String> cancelRegistration(@PathVariable Long activityId, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            registrationService.cancelRegistration(userId, activityId);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @GetMapping("/page")
    public Result<Page<Registration>> getRegistrationPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long activityId) {
        Page<Registration> page = registrationService.getRegistrationPage(pageNum, pageSize, userId, activityId);
        return Result.success(page);
    }
    
    @GetMapping("/my")
    public Result<Page<Registration>> getMyRegistrations(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Page<Registration> page = registrationService.getRegistrationPage(pageNum, pageSize, userId, null);
        return Result.success(page);
    }
    
    @PutMapping
    public Result<String> updateRegistration(@RequestBody Registration registration) {
        registrationService.updateById(registration);
        return Result.success();
    }
}
