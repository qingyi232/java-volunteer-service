package com.volunteer.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.volunteer.common.Result;
import com.volunteer.entity.Announcement;
import com.volunteer.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/announcement")
public class AnnouncementController {
    @Autowired
    private AnnouncementService announcementService;
    
    @GetMapping("/page")
    public Result<Page<Announcement>> getAnnouncementPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String title) {
        Page<Announcement> page = announcementService.getAnnouncementPage(pageNum, pageSize, title);
        return Result.success(page);
    }
    
    @GetMapping("/list")
    public Result<Page<Announcement>> getAnnouncementList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Announcement> page = announcementService.getAnnouncementPage(pageNum, pageSize, null);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<Announcement> getAnnouncement(@PathVariable Long id) {
        Announcement announcement = announcementService.getById(id);
        return Result.success(announcement);
    }
    
    @PostMapping
    public Result<String> addAnnouncement(@RequestBody Announcement announcement) {
        announcementService.save(announcement);
        return Result.success();
    }
    
    @PutMapping
    public Result<String> updateAnnouncement(@RequestBody Announcement announcement) {
        announcementService.updateById(announcement);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<String> deleteAnnouncement(@PathVariable Long id) {
        announcementService.removeById(id);
        return Result.success();
    }
}
