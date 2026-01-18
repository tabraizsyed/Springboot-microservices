package com.example.department_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    private Integer departmentNo;

    private String departmentName;
    private String departmentLocation;

    public Department() {
    }

    public Department(Integer departmentNo, String departmentName, String departmentLocation) {
        this.departmentNo = departmentNo;
        this.departmentName = departmentName;
        this.departmentLocation = departmentLocation;
    }

    public Department(Integer departmentNo) {
        this.departmentNo = departmentNo;
    }

    public Department(Integer departmentNo, String departmentName) {
        this.departmentNo = departmentNo;
        this.departmentName = departmentName;
    }

    public Integer getDepartmentNo() {
        return departmentNo;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentLocation() {
        return departmentLocation;
    }

    public void setDepartmentNo(Integer departmentNo) {
        this.departmentNo = departmentNo;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setDepartmentLocation(String departmentLocation) {
        this.departmentLocation = departmentLocation;
    }
}
