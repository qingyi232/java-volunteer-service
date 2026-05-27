package com.volunteer.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/file")
public class FileController {

    @Value("${file.upload.path:uploads}")
    private String uploadPath;

    @Value("${server.port:8080}")
    private String serverPort;

    /**
     * 上传图片文件
     */
    @PostMapping("/upload")
    public Map<String, Object> uploadFile(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            System.out.println("收到文件上传请求: " + (file != null ? file.getOriginalFilename() : "null"));
            
            if (file == null || file.isEmpty()) {
                result.put("code", 400);
                result.put("message", "文件不能为空");
                return result;
            }

            // 检查文件类型
            String contentType = file.getContentType();
            System.out.println("文件类型: " + contentType);
            
            if (contentType == null || !contentType.startsWith("image/")) {
                result.put("code", 400);
                result.put("message", "只能上传图片文件");
                return result;
            }

            // 获取项目根目录的绝对路径
            String projectPath = System.getProperty("user.dir");
            File uploadDir = new File(projectPath, uploadPath);
            
            // 创建上传目录
            if (!uploadDir.exists()) {
                boolean created = uploadDir.mkdirs();
                System.out.println("创建上传目录: " + uploadDir.getAbsolutePath() + ", 结果: " + created);
                if (!created) {
                    result.put("code", 500);
                    result.put("message", "无法创建上传目录");
                    return result;
                }
            }
            
            System.out.println("上传目录: " + uploadDir.getAbsolutePath());

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = UUID.randomUUID().toString() + extension;

            // 保存文件到绝对路径
            File targetFile = new File(uploadDir, filename);
            file.transferTo(targetFile);
            System.out.println("文件保存成功: " + targetFile.getAbsolutePath());

            // 返回文件访问URL
            String fileUrl = "http://localhost:" + serverPort + "/uploads/" + filename;
            
            // 使用统一的返回格式
            Map<String, Object> data = new HashMap<>();
            data.put("success", true);
            data.put("url", fileUrl);
            data.put("filename", filename);
            
            result.put("code", 200);
            result.put("message", "上传成功");
            result.put("data", data);
            
            System.out.println("返回URL: " + fileUrl);
            
        } catch (IOException e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "上传失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 通过URL保存图片
     */
    @PostMapping("/save-url")
    public Map<String, Object> saveImageUrl(@RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        String imageUrl = params.get("url");
        
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            result.put("code", 400);
            result.put("message", "图片URL不能为空");
            return result;
        }

        // 直接返回URL（不下载到本地）
        Map<String, Object> data = new HashMap<>();
        data.put("success", true);
        data.put("url", imageUrl);
        
        result.put("code", 200);
        result.put("message", "保存成功");
        result.put("data", data);
        
        return result;
    }
}
