package com.smartattendance.system.model;

import jakarta.persistence.Entity;

@Entity
public class Manager extends Person {

    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
