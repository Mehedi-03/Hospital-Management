package Management;

import java.util.ArrayList;
import java.util.Scanner;

public class Hospital_Management {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n🏥 HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View Patients");
            System.out.println("4. View Doctors");
            System.out.println("5. Search Patient");
            System.out.println("6. Assign Doctor to Patient");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> addDoctor();
                case 3 -> viewPatients();
                case 4 -> viewDoctors();
                case 5 -> searchPatient();
                case 6 -> assignDoctorToPatient();
                case 7 -> {
                    System.out.println("Thank you! Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void addPatient() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();
        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(id, name, age, gender, disease));
        System.out.println("✅ Patient added successfully!");
    }

    static void addDoctor() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        doctors.add(new Doctor(id, name, specialization));
        System.out.println("✅ Doctor added successfully!");
    }

    static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
        } else {
            for (Patient p : patients)
                p.display();
        }
    }

    static void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
        } else {
            for (Doctor d : doctors)
                d.display();
        }
    }

    static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        int id = sc.nextInt();
        for (Patient p : patients) {
            if (p.id == id) {
                p.display();
                return;
            }
        }
        System.out.println("❌ Patient not found!");
    }

    static void assignDoctorToPatient() {
        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();
        Patient selectedPatient = null;

        for (Patient p : patients) {
            if (p.id == patientId) {
                selectedPatient = p;
                break;
            }
        }

        if (selectedPatient == null) {
            System.out.println("❌ Patient not found!");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();
        Doctor selectedDoctor = null;

        for (Doctor d : doctors) {
            if (d.id == doctorId) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedDoctor == null) {
            System.out.println("❌ Doctor not found!");
            return;
        }

        selectedPatient.assignedDoctor = selectedDoctor;
        System.out.println("✅ Doctor " + selectedDoctor.name + " assigned to patient " + selectedPatient.name + " successfully!");
    }
}
