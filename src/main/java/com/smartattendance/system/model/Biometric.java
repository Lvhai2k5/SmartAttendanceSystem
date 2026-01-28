package com.smartattendance.system.model;

import jakarta.persistence.Entity;

@Entity
public class Biometric extends RecognitionMethod {

    private String biometricType;

    @Override
    public boolean recognize(Employee employee) {
        // giả lập xác thực sinh trắc học
        return true;
    }

    public String getBiometricType() {
        return biometricType;
    }

    public void setBiometricType(String biometricType) {
        this.biometricType = biometricType;
    }
}
