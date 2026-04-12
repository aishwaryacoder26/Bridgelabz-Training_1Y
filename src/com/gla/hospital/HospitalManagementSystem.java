package com.gla.hospital;

public class HospitalManagementSystem {
    public static void main(String[] args) {

        Patient p1 = new InPatient(101, "Rahul", 30, 5, 2000);
        Patient p2 = new OutPatient(102, "Priya", 25, 500);

        p1.setDiagnosis("Surgery");
        p1.addRecord("Admitted for operation");
        p1.addRecord("Recovered well");

        System.out.println("\n--- InPatient Details ---");
        p1.getPatientDetails();
        System.out.println("Diagnosis: " + p1.getDiagnosis());
        p1.viewRecords();
        System.out.println("Bill: ₹" + p1.calculateBill());

        p2.setDiagnosis("Fever");
        p2.addRecord("Visited OPD");

        System.out.println("\n--- OutPatient Details ---");
        p2.getPatientDetails();
        System.out.println("Diagnosis: " + p2.getDiagnosis());
        p2.viewRecords();
        System.out.println("Bill: ₹" + p2.calculateBill());
    }
}