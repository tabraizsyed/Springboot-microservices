package com.example.Employeeservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    private Integer employeeNo;
    private String employeeName;
    private Integer salary;
    private Integer departmentNo;


    public Employee() {
    }

    public Employee(Integer employeeNo) {
        this.employeeNo = employeeNo;
    }

    public Employee(Integer employeeNo, String employeeName) {
        this.employeeNo = employeeNo;
        this.employeeName = employeeName;
    }

    public Employee(Integer employeeNo, String employeeName, Integer salary) {
        this.employeeNo = employeeNo;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    public Employee(Integer employeeNo, String employeeName, Integer salary, Integer departmentNo) {
        this.employeeNo = employeeNo;
        this.employeeName = employeeName;
        this.salary = salary;
        this.departmentNo = departmentNo;
    }

    public Integer getEmployeeNo() {
        return employeeNo;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Integer getSalary() {
        return salary;
    }

    public Integer getDepartmentNo() {
        return departmentNo;
    }

    public void setEmployeeNo(Integer employeeNo) {
        this.employeeNo = employeeNo;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public void setDepartmentNo(Integer departmentNo) {
        this.departmentNo = departmentNo;
    }
}
