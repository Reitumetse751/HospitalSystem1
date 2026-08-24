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
 * Represents the category of a patient.
 * Used to differentiate between types of patients and their bed requirements.
 */
public enum PatientCategory {
    INPATIENT,      // Requires a bed in the ward
    OUTPATIENT,     // Does not require a bed
    EMERGENCY       // Does not require a bed
}