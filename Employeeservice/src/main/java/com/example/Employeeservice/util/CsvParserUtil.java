package com.example.Employeeservice.util;

import com.example.Employeeservice.Entity.Employee;
import org.springframework.core.ExceptionDepthComparator;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvParserUtil {

    public static List<Employee> parse (File file){
        List<Employee> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine())!= null){
                String[] data = line.split(",");
                Employee e = new Employee();
                e.setEmployeeNo(Integer.parseInt(data[0]));
                e.setEmployeeName(data[1]);
                e.setSalary(Integer.parseInt(data[2]));
                e.setDepartmentNo(Integer.parseInt(data[3]));
                list.add(e);
            }
        }
            catch(Exception ex)
            {
                throw new RuntimeException(ex);
            }
            return list;

    }
}
