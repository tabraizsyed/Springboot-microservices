package com.example.Employeeservice.controller;

import com.example.Employeeservice.service.BulkEmployeeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/files")
public class FileUploadCotroller {


    private static final String UPLOAD_DIR = "D:/Employeeservice/uploads/";

    @PostMapping("/upload")
    public String uploadFile(@RequestParam MultipartFile file) throws IOException{
        File dir = new File(UPLOAD_DIR);
        if(!dir.exists()) dir.mkdirs();
        file.transferTo(new File(UPLOAD_DIR + file.getOriginalFilename()));
        return "File Upload Successfully";
    }
}
