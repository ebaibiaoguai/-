package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.enums.ResultCodeEunm;
import com.tedu.vehicle.exception.BusinessException;
import io.swagger.annotations.Api;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/file")
@Api(tags = "文件上传模块")
public class FileController {
    private static final Logger log =
            LoggerFactory.getLogger(FileController.class);

    @Value("${spring.profiles.active}")
    private String active;

    @Value("${upload.linux-dir-url}")
    private String linuxDirUrl;

    @Value("${upload.linux-img-prefix}")
    private String linuxImgPrefix;

    @PostMapping("/upload")
    public CommonResult<String> upload(
            @RequestParam("file") MultipartFile multipartFile
    ) throws IOException {
        // 获取文件名称,二次设置文件名称
        String uuid = UUID.randomUUID().toString().replace("-", "").toLowerCase();
        String originalFilename = multipartFile.getOriginalFilename();
        int i = originalFilename.lastIndexOf(".");
        String newFileName = uuid.concat(originalFilename.substring(i));

        // 上传文件/图像到指定文件夹（这里可以改成你想存放地址的相对路径）
        String filePath;
        //本地Windows系统上传地址
        if (Constance.LOCAL_PROFILE.equals(active)) {
            filePath = Constance.WINDOWS_DIR_URL;
        } else {
            //兼容部署时得linux系统
            filePath = linuxDirUrl;
        }
        log.info(filePath);

        File savePos = new File(filePath);
        if (!savePos.exists()) {
            boolean mkdir = savePos.mkdir();
            if (!mkdir) {
                throw new BusinessException(ResultCodeEunm.CREATE_DIR_FAILED);
            }
        }
        // 获取存放位置的规范路径
        String realPath = savePos.getCanonicalPath();
        // 上传该文件/图像至该文件夹下
        multipartFile.transferTo(new File(realPath + Constance.SLASH + newFileName));

        if (Constance.LOCAL_PROFILE.equals(active)) {
            return CommonResult.success(realPath + Constance.BACK_SLASH + newFileName);
        } else {
            //兼容部署时得linux系统
            return CommonResult.success(linuxImgPrefix + newFileName);
        }
    }
}
