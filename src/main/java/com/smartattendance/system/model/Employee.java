package com.smartattendance.system.model;

import jakarta.persistence.Entity;

@Entity
public class Employee extends Person {

    private String employeeCode;
    private String department;

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
