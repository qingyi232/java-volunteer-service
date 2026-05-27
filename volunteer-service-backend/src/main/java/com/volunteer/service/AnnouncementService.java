package com.volunteer.service;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.volunteer.entity.Announcement;
import com.volunteer.mapper.AnnouncementMapper;
import org.springframework.stereotype.Service;

@Service
public class AnnouncementService extends ServiceImpl<AnnouncementMapper, Announcement> {
    
    public Page<Announcement> getAnnouncementPage(Integer pageNum, Integer pageSize, String title) {
        Page<Announcement> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Announcement> wrapper = new LambdaQueryWrapper<>();
        
        if (StrUtil.isNotBlank(title)) {
            wrapper.like(Announcement::getTitle, title);
        }
        
        wrapper.orderByDesc(Announcement::getCreateTime);
        return this.page(page, wrapper);
    }
}
