package com.example.Employeeservice.service;

import com.example.Employeeservice.Entity.Employee;
import com.example.Employeeservice.Repository.EmployeeRepo;
import com.example.Employeeservice.messaging.KafkaProducer;
import com.example.Employeeservice.util.CsvParserUtil;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class BulkEmployeeService {

    private final EmployeeRepo repo;
    private final KafkaProducer producer;
    public BulkEmployeeService(EmployeeRepo repo, KafkaProducer producer){
        this.repo = repo;
        this.producer = producer;
    }

    public void processCsv(File file){

        producer.sendMessage("BULK_UPLOAD_STARTED");
        List<Employee> employees = CsvParserUtil.parse(file);
        repo.saveAll(employees);

        producer.sendMessage("BULK_UPLOAD_COMPLETED");
    }
}
