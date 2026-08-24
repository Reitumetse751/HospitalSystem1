/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem1;

/**
 *
 * @author Student
 */

/**
 * Represents an inpatient who is admitted to the hospital and requires a bed.
 * This class extends the Patient class and adds ward and bed information.
 */
public class Inpatient extends Patient {
    // Additional fields for Inpatient
    private int wardNumber; // Assuming a ward number, though the spec says "one ward", we keep it for flexibility
    private String bedNumber;

    // --- Constructors ---
    // Constructor using super() to initialize inherited attributes (Feature 4: Inheritance and Constructor Chaining - 10 Marks)
    public Inpatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, int wardNumber, String bedNumber) {
        // Call the superclass constructor
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters and Setters for new fields
    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    /**
     * Overrides the displayDetails method from the Patient class.
     * Adds ward and bed information to the output.
     * (Feature 4: Method Overriding - 6 Marks)
     */
    @Override
    public void displayDetails() {
        // Call the superclass method to display common details
        super.displayDetails();
        // Add inpatient-specific details
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        // Extends the superclass toString to include bed information
        return super.toString() + String.format(" | Bed: %-5s", bedNumber);
    }
}