package com.kai.tlias.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kai.tlias.pojo.Result;
import com.kai.tlias.utils.UpLoadUtils;

import lombok.extern.slf4j.Slf4j;

// 虽然为post方法 但是由于再属性中设置的是multipart/form-data 所以会自动将数据封装在MultipartFile中 不需要用@RequestBody
@Slf4j
@RestController
public class UploadController {

    @Autowired
    private UpLoadUtils upLoadUtils;
    @RequestMapping(value = "/upload",method = RequestMethod.POST)
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传开始");
        // 获取文件名
        String originalFilename = file.getOriginalFilename();
        // 上传文件并获取文件访问地址
        String url = upLoadUtils.upload(originalFilename,file.getBytes());
        
        return Result.success(url);
    }
}
