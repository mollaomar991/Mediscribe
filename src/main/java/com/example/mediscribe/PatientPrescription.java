package com.example.mediscribe;

public class PatientPrescription {

    private String name;
    private String id;
    private int prescriptionNumber;

    public PatientPrescription(String name, String id, int prescriptionNumber) {
        this.name = name;
        this.id = id;
        this.prescriptionNumber = prescriptionNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPrescriptionNumber() {
        return prescriptionNumber;
    }

    public void setPrescriptionNumber(int prescriptionNumber) {
        this.prescriptionNumber = prescriptionNumber;
    }
}
