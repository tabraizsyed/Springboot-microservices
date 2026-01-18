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
public class BulkUploadController {

    private final BulkEmployeeService bulkEmployeeService;

    public BulkUploadController(BulkEmployeeService bulkEmployeeService) {
        this.bulkEmployeeService = bulkEmployeeService;
    }

    @PostMapping("/bulk-upload")
    public String bulkUpload(@RequestParam MultipartFile file) throws IOException {

        File csvFile = new File("uploads/" + file.getOriginalFilename());
        file.transferTo(csvFile);

        bulkEmployeeService.processCsv(csvFile);

        return "Bulk upload Processing Started";
    }
}
