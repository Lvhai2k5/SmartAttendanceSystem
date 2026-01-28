package com.smartattendance.system.model;

import jakarta.persistence.Entity;

@Entity
public class Fingerprint extends RecognitionMethod {

    private String fingerprintHash;

    @Override
    public boolean recognize(Employee employee) {
        // giả lập xác thực vân tay
        return true;
    }

    public String getFingerprintHash() {
        return fingerprintHash;
    }

    public void setFingerprintHash(String fingerprintHash) {
        this.fingerprintHash = fingerprintHash;
    }
}
