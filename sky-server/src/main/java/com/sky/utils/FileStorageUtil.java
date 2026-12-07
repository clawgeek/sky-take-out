package com.sky.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 本地文件存储工具类（替代阿里云 OSS，便于离线运行）
 * 上传后的文件通过 /images/** 静态资源映射访问
 */
@Component
@Slf4j
public class FileStorageUtil {

    @Value("${sky.upload.path:./upload}")
    private String uploadPath;

    public String upload(byte[] content, String objectName) throws IOException {
        Path dir = Paths.get(uploadPath);
        if (!Files.exists(dir)) {
            Files.createDirectories(dir);
        }
        File target = dir.resolve(objectName).toFile();
        Files.write(target.toPath(), content);
        log.info("文件保存至：{}", target.getAbsolutePath());
        return "/images/" + objectName;
    }
}
