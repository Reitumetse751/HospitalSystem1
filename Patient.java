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
 * Represents a general patient in the hospital system.
 * This is the base class for all patient types.
 * It demonstrates encapsulation, constructors, and basic methods.
 */
public class Patient {
    // Private fields for encapsulation (Feature 4: Encapsulation - 6 Marks)
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;

    // --- Constructors ---
    // Default constructor
    public Patient() {
    }

    // Parameterized constructor for creating a new patient
    public Patient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory category) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }

    // --- Getters and Setters (Encapsulation) ---
    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public PatientCategory getCategory() {
        return category;
    }

    public void setCategory(PatientCategory category) {
        this.category = category;
    }

    /**
     * Displays the patient's details.
     * This method is designed to be overridden by subclasses.
     * (Feature 4: Method Overriding - 6 Marks)
     */
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Medical Condition: " + medicalCondition);
        System.out.println("Category: " + category);
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-15s | %-10s", patientId, firstName + " " + lastName, category);
    }
    
}


   
      