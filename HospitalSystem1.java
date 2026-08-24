/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalsystem1;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The main class for the Hospital Patient Admission System.
 * It manages patients (CRUD), beds (allocation/release), and generates reports.
 * This class demonstrates the use of ArrayLists, 2D arrays, loops, and exception handling.
 */
public class HospitalSystem1 {
    // --- Constants ---
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BEDS = ROWS * COLS;

    // --- Data Storage (In-Memory) ---
    // ArrayList for storing Patient objects (Feature 1: Patient Management)
    private ArrayList<Patient> patients = new ArrayList<>();
    // 2D Array to represent the ward bed layout (Feature 2: Bed Management - Ward Bed Layout - 5 Marks)
    private String[][] wardLayout = new String[ROWS][COLS];

    // A reference list to keep track of which beds are occupied and by which patient.
    // This is for efficient allocation/deallocation.
    private String[] bedOccupancy = new String[TOTAL_BEDS]; // Stores Patient ID or null

    // Scanner for user input
    private Scanner scanner = new Scanner(System.in);

    // --- Constructor ---
    public HospitalSystem1() {
        initializeWard();
    }

    /**
     * Initializes the ward layout with default bed numbers (e.g., B01, B02...).
     */
    private void initializeWard() {
        int bedCounter = 1;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                wardLayout[row][col] = String.format("B%02d", bedCounter++);
                bedOccupancy[bedCounter - 2] = null; // Initialize occupancy as empty
            }
        }
    }

    // ========================================================================
    // FEATURE 1: PATIENT MANAGEMENT (20 Marks)
    // ========================================================================

    /**
     * Displays the main patient management menu and handles user choices.
     */
    public void showPatientMenu() {
        int choice = -1;
        do {
            System.out.println("\n=== PATIENT MANAGEMENT ===");
            System.out.println("1. Register a New Patient");
            System.out.println("2. Search for a Patient by ID");
            System.out.println("3. Update Patient Details");
            System.out.println("4. Delete a Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                switch (choice) {
                    case 1:
                        registerPatient();
                        break;
                    case 2:
                        searchAndDisplayPatient();
                        break;
                    case 3:
                        updatePatient();
                        break;
                    case 4:
                        deletePatient();
                        break;
                    case 5:
                        displayAllPatients();
                        break;
                    case 6:
                        System.out.println("Returning to Main Menu...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear the invalid input
            }
        } while (choice != 6);
    }

    /**
     * Registers a new patient. (Feature 1: Register Patient - 5 Marks)
     * Prevents duplicate Patient IDs.
     * Only Inpatients can be allocated a bed.
     */
    private void registerPatient() {
        System.out.println("\n--- Register New Patient ---");

        // --- Input Patient Details ---
        String patientId;
        while (true) {
            System.out.print("Enter Patient ID: ");
            patientId = scanner.nextLine().trim();
            if (findPatientById(patientId) != null) {
                System.out.println("Error: Patient ID already exists. Please use a unique ID.");
            } else if (patientId.isEmpty()) {
                System.out.println("Error: Patient ID cannot be empty.");
            } else {
                break;
            }
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();

        int age = -1;
        while (age < 0 || age > 150) {
            try {
                System.out.print("Enter Age: ");
                age = scanner.nextInt();
                scanner.nextLine();
                if (age < 0 || age > 150) {
                    System.out.println("Error: Please enter a valid age (0-150).");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input for age. Please enter a number.");
                scanner.next();
            }
        }

        System.out.print("Enter Gender (M/F): ");
        String gender = scanner.nextLine().trim().toUpperCase();
        while (!gender.equals("M") && !gender.equals("F")) {
            System.out.print("Invalid gender. Please enter M or F: ");
            gender = scanner.nextLine().trim().toUpperCase();
        }

        System.out.print("Enter Medical Condition: ");
        String medicalCondition = scanner.nextLine().trim();

        // Select Patient Category using Enum (Feature 4: Enum)
        System.out.println("Select Patient Category:");
        PatientCategory[] categories = PatientCategory.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }
        int categoryChoice = -1;
        PatientCategory selectedCategory = null;
        while (selectedCategory == null) {
            try {
                System.out.print("Enter choice (1-" + categories.length + "): ");
                categoryChoice = scanner.nextInt();
                scanner.nextLine();
                if (categoryChoice >= 1 && categoryChoice <= categories.length) {
                    selectedCategory = categories[categoryChoice - 1];
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        // --- Create the Patient Object ---
        Patient newPatient;
        boolean isInpatient = selectedCategory == PatientCategory.INPATIENT;

        if (isInpatient) {
            // If Inpatient, they need a bed. Attempt to allocate one.
            String bedNumber = allocateBed();
            if (bedNumber == null) {
                System.out.println("Error: No beds available. Patient cannot be registered as Inpatient.");
                System.out.println("Please register the patient as Outpatient or Emergency, or discharge a patient first.");
                return;
            }
            // Create an Inpatient object
            newPatient = new Inpatient(patientId, firstName, lastName, age, gender, medicalCondition, 1, bedNumber);
            // Mark the bed as occupied
            int bedIndex = getBedIndex(bedNumber);
            bedOccupancy[bedIndex] = patientId;
            System.out.println("Bed " + bedNumber + " allocated to patient " + patientId);
        } else {
            // For Outpatient and Emergency, just use the base Patient class.
            newPatient = new Patient(patientId, firstName, lastName, age, gender, medicalCondition, selectedCategory);
        }

        // Add the patient to the list
        patients.add(newPatient);
        System.out.println("Patient registered successfully!");
        newPatient.displayDetails(); // Shows the details of the newly registered patient
    }

    /**
     * Searches for a patient by ID and displays their details.
     * (Feature 1: Search and Display Patient - 4 Marks)
     */
    private void searchAndDisplayPatient() {
        System.out.println("\n--- Search Patient by ID ---");
        System.out.print("Enter Patient ID to search: ");
        String patientId = scanner.nextLine().trim();

        Patient patient = findPatientById(patientId);
        if (patient != null) {
            System.out.println("Patient found:");
            patient.displayDetails();
        } else {
            System.out.println("Patient with ID " + patientId + " not found.");
        }
    }

    /**
     * Updates an existing patient's details. (Feature 1: Update Patient Details - 4 Marks)
     */
    private void updatePatient() {
        System.out.println("\n--- Update Patient Details ---");
        System.out.print("Enter Patient ID to update: ");
        String patientId = scanner.nextLine().trim();

        Patient patient = findPatientById(patientId);
        if (patient == null) {
            System.out.println("Patient with ID " + patientId + " not found.");
            return;
        }

        System.out.println("Updating details for patient: " + patientId);
        System.out.println("(Press Enter to keep the current value)");

        // Update basic fields
        System.out.print("Enter new First Name [" + patient.getFirstName() + "]: ");
        String newFirstName = scanner.nextLine().trim();
        if (!newFirstName.isEmpty()) {
            patient.setFirstName(newFirstName);
        }

        System.out.print("Enter new Last Name [" + patient.getLastName() + "]: ");
        String newLastName = scanner.nextLine().trim();
        if (!newLastName.isEmpty()) {
            patient.setLastName(newLastName);
        }

        try {
            System.out.print("Enter new Age [" + patient.getAge() + "]: ");
            String ageInput = scanner.nextLine().trim();
            if (!ageInput.isEmpty()) {
                int newAge = Integer.parseInt(ageInput);
                if (newAge >= 0 && newAge <= 150) {
                    patient.setAge(newAge);
                } else {
                    System.out.println("Invalid age. Keeping current age.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format. Keeping current age.");
        }

        System.out.print("Enter new Gender (M/F) [" + patient.getGender() + "]: ");
        String newGender = scanner.nextLine().trim().toUpperCase();
        if (!newGender.isEmpty() && (newGender.equals("M") || newGender.equals("F"))) {
            patient.setGender(newGender);
        }

        System.out.print("Enter new Medical Condition [" + patient.getMedicalCondition() + "]: ");
        String newCondition = scanner.nextLine().trim();
        if (!newCondition.isEmpty()) {
            patient.setMedicalCondition(newCondition);
        }

        // Note: Category and Bed allocation changes are complex and not required for this basic update.
        // For simplicity, we are not allowing category changes in this version.
        System.out.println("Patient details updated successfully.");
        patient.displayDetails();
    }

    /**
     * Deletes a patient record. (Feature 1: Delete Patient - 4 Marks)
     * Also releases their bed if they are an Inpatient.
     */
    private void deletePatient() {
        System.out.println("\n--- Delete Patient ---");
        System.out.print("Enter Patient ID to delete: ");
        String patientId = scanner.nextLine().trim();

        Patient patient = findPatientById(patientId);
        if (patient == null) {
            System.out.println("Patient with ID " + patientId + " not found.");
            return;
        }

        // Check if patient is an Inpatient and release their bed
        if (patient instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) patient;
            String bedNumber = inpatient.getBedNumber();
            releaseBed(bedNumber);
            System.out.println("Bed " + bedNumber + " has been released.");
        }

        // Remove patient from the list
        patients.remove(patient);
        System.out.println("Patient " + patientId + " has been deleted.");
    }

    /**
     * Displays all registered patients.
     * (Feature 1: Display All Patients & Feature 3: Patient Report - 5 Marks)
     */
    private void displayAllPatients() {
        System.out.println("\n=== ALL REGISTERED PATIENTS ===");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        System.out.println("ID         | Name            | Category   | Bed");
        System.out.println("-----------------------------------------------");
        for (Patient p : patients) {
            System.out.println(p);
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Total Patients: " + patients.size());
    }

    // ========================================================================
    // FEATURE 2: BED MANAGEMENT (20 Marks)
    // ========================================================================

    /**
     * Displays the bed management menu and handles user choices.
     */
    public void showBedMenu() {
        int choice = -1;
        do {
            System.out.println("\n=== BED MANAGEMENT ===");
            System.out.println("1. Display Ward Layout");
            System.out.println("2. Display Available Beds");
            System.out.println("3. Display Occupied Beds");
            System.out.println("4. Allocate a Bed to a Patient");
            System.out.println("5. Release a Bed");
            System.out.println("6. Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        displayWardLayout();
                        break;
                    case 2:
                        displayAvailableBeds();
                        break;
                    case 3:
                        displayOccupiedBeds();
                        break;
                    case 4:
                        allocateBedToPatient();
                        break;
                    case 5:
                        releaseBedFromPatient();
                        break;
                    case 6:
                        System.out.println("Returning to Main Menu...");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                scanner.next();
            }
        } while (choice != 6);
    }

    /**
     * Displays the complete ward layout.
     * (Feature 2: Display Bed Information & Ward Bed Layout - 7 Marks)
     * Uses nested loops to iterate through the 2D array.
     */
    private void displayWardLayout() {
        System.out.println("\n=== WARD LAYOUT ===");
        System.out.println("Legend: Bed# [Patient ID] or [Available]");
        System.out.println("--------------------------------------------");
        for (int row = 0; row < ROWS; row++) {
            System.out.print("Row " + (row + 1) + ": ");
            for (int col = 0; col < COLS; col++) {
                String bedNumber = wardLayout[row][col];
                int bedIndex = getBedIndex(bedNumber);
                String patientId = bedOccupancy[bedIndex];
                String status = (patientId == null) ? "Available" : patientId;
                System.out.printf("%-10s", bedNumber + "[" + status + "] ");
            }
            System.out.println();
        }
        System.out.println("--------------------------------------------");
    }

    /**
     * Displays all available (empty) beds.
     * (Feature 2: Display Bed Information - 7 Marks)
     */
    private void displayAvailableBeds() {
        System.out.println("\n=== AVAILABLE BEDS ===");
        boolean hasAvailable = false;
        for (int i = 0; i < bedOccupancy.length; i++) {
            if (bedOccupancy[i] == null) {
                System.out.print(wardLayout[i / COLS][i % COLS] + " ");
                hasAvailable = true;
            }
        }
        if (!hasAvailable) {
            System.out.println("No available beds.");
        } else {
            System.out.println("\nTotal Available: " + getAvailableBedCount());
        }
    }

    /**
     * Displays all occupied beds and the patient in them.
     * (Feature 2: Display Bed Information - 7 Marks)
     */
    private void displayOccupiedBeds() {
        System.out.println("\n=== OCCUPIED BEDS ===");
        boolean hasOccupied = false;
        for (int i = 0; i < bedOccupancy.length; i++) {
            String patientId = bedOccupancy[i];
            if (patientId != null) {
                String bedNumber = wardLayout[i / COLS][i % COLS];
                System.out.println(bedNumber + " -> Patient: " + patientId);
                hasOccupied = true;
            }
        }
        if (!hasOccupied) {
            System.out.println("No occupied beds.");
        } else {
            System.out.println("Total Occupied: " + getOccupiedBedCount());
        }
    }

    /**
     * Allocates an available bed to an Inpatient.
     * (Feature 2: Allocate and Release Beds - 8 Marks)
     */
    private void allocateBedToPatient() {
        System.out.println("\n--- Allocate a Bed to an Inpatient ---");
        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine().trim();

        Patient patient = findPatientById(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        if (!(patient instanceof Inpatient)) {
            System.out.println("Error: Only Inpatients can be allocated a bed.");
            return;
        }

        Inpatient inpatient = (Inpatient) patient;
        if (inpatient.getBedNumber() != null && !inpatient.getBedNumber().isEmpty()) {
            System.out.println("This patient is already allocated to bed " + inpatient.getBedNumber());
            return;
        }

        // Allocate a bed
        String newBedNumber = allocateBed();
        if (newBedNumber == null) {
            System.out.println("No beds available for allocation.");
            return;
        }

        // Update the patient's bed number
        inpatient.setBedNumber(newBedNumber);
        int bedIndex = getBedIndex(newBedNumber);
        bedOccupancy[bedIndex] = patientId; // Mark as occupied
        System.out.println("Bed " + newBedNumber + " successfully allocated to " + patientId);
    }

    /**
     * Releases a bed from a patient.
     * (Feature 2: Allocate and Release Beds - 8 Marks)
     */
    private void releaseBedFromPatient() {
        System.out.println("\n--- Release a Bed ---");
        System.out.print("Enter Bed Number (e.g., B01): ");
        String bedNumber = scanner.nextLine().trim().toUpperCase();

        int bedIndex = getBedIndex(bedNumber);
        if (bedIndex == -1) {
            System.out.println("Invalid bed number.");
            return;
        }

        if (bedOccupancy[bedIndex] == null) {
            System.out.println("Bed " + bedNumber + " is already available.");
            return;
        }

        String patientId = bedOccupancy[bedIndex];
        // Release the bed
        releaseBed(bedNumber);
        // Update the patient record
        Patient patient = findPatientById(patientId);
        if (patient instanceof Inpatient) {
            ((Inpatient) patient).setBedNumber(null);
        }
        System.out.println("Bed " + bedNumber + " released from patient " + patientId + ".");
    }

    /**
     * Finds an available bed and returns its number.
     * @return The bed number (e.g., "B05") or null if none available.
     */
    private String allocateBed() {
        for (int i = 0; i < bedOccupancy.length; i++) {
            if (bedOccupancy[i] == null) {
                return wardLayout[i / COLS][i % COLS];
            }
        }
        return null; // No available beds
    }

    /**
     * Releases a specific bed.
     * @param bedNumber The bed number to release.
     */
    private void releaseBed(String bedNumber) {
        int index = getBedIndex(bedNumber);
        if (index != -1) {
            bedOccupancy[index] = null;
        }
    }

    /**
     * Helper method to get the index of a bed in the occupancy array.
     * @param bedNumber The bed number (e.g., "B01").
     * @return The index (0-19) or -1 if not found.
     */
    private int getBedIndex(String bedNumber) {
        for (int i = 0; i < TOTAL_BEDS; i++) {
            int row = i / COLS;
            int col = i % COLS;
            if (wardLayout[row][col].equals(bedNumber)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Gets the count of available beds.
     * @return The number of available beds.
     */
    private int getAvailableBedCount() {
        int count = 0;
        for (String occupancy : bedOccupancy) {
            if (occupancy == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Gets the count of occupied beds.
     * @return The number of occupied beds.
     */
    private int getOccupiedBedCount() {
        return TOTAL_BEDS - getAvailableBedCount();
    }

    // ========================================================================
    // FEATURE 3: REPORTS (15 Marks)
    // ========================================================================

    /**
     * Generates and displays various reports.
     * (Feature 3: Reports - 15 Marks)
     */
    public void showReports() {
        System.out.println("\n=== WARD REPORTS ===");
        System.out.println("1. Display All Patients (Patient Report)");
        System.out.println("2. Display Ward Occupancy Summary");
        System.out.println("3. Display Patients Sorted by Surname");
        System.out.println("4. Display Patients Sorted by ID");
        System.out.println("5. Return to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    displayAllPatients(); // Reuse existing method
                    break;
                case 2:
                    displayOccupancyReport();
                    break;
                case 3:
                    sortAndDisplayPatients(Comparator.comparing(Patient::getLastName));
                    break;
                case 4:
                    sortAndDisplayPatients(Comparator.comparing(Patient::getPatientId));
                    break;
                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            scanner.next();
        }
    }

    /**
     * Displays the bed occupancy report.
     * (Feature 3: Bed Occupancy Report - 5 Marks)
     */
    private void displayOccupancyReport() {
        System.out.println("\n=== BED OCCUPANCY REPORT ===");
        int available = getAvailableBedCount();
        int occupied = getOccupiedBedCount();
        double occupancyPercentage = (double) occupied / TOTAL_BEDS * 100;

        System.out.println("Total Beds: " + TOTAL_BEDS);
        System.out.println("Occupied Beds: " + occupied);
        System.out.println("Available Beds: " + available);
        System.out.printf("Occupancy Percentage: %.2f%%\n", occupancyPercentage);
    }

    /**
     * Sorts and displays patients using a given comparator.
     * (Feature 3: Sorting and Data Processing - 5 Marks)
     * @param comparator The comparator to sort by.
     */
    private void sortAndDisplayPatients(Comparator<Patient> comparator) {
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        ArrayList<Patient> sortedList = new ArrayList<>(patients);
        sortedList.sort(comparator);
        System.out.println("\n--- Sorted Patients ---");
        for (Patient p : sortedList) {
            System.out.println(p);
        }
    }

    // ========================================================================
    // HELPER METHODS
    // ========================================================================

    /**
     * Finds a patient by their ID.
     * @param patientId The patient's ID to search for.
     * @return The Patient object if found, else null.
     */
    private Patient findPatientById(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }
        return null;
    }

    // ========================================================================
    // MAIN MENU (Console-Based)
    // ========================================================================

    /**
     * Displays the main menu and controls the application flow.
     */
    public void start() {
        int choice = -1;
        do {
            System.out.println("\n=====================================");
            System.out.println("  HOSPITAL PATIENT ADMISSION SYSTEM  ");
            System.out.println("=====================================");
            System.out.println("1. Patient Management");
            System.out.println("2. Bed Management");
            System.out.println("3. Reports");
            System.out.println("4. Exit System");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        showPatientMenu();
                        break;
                    case 2:
                        showBedMenu();
                        break;
                    case 3:
                        showReports();
                        break;
                    case 4:
                        System.out.println("Thank you for using the Hospital System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        } while (choice != 4);
    }

    /**
     * The main entry point of the application.
     */
    public static void main(String[] args) {
        HospitalSystem1 system = new HospitalSystem1();
        system.start();
    }
}
