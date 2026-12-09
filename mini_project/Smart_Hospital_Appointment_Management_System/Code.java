package mini_project.Smart_Hospital_Appointment_Management_System;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.function.*;

class Doctor {
    int id;
    String name;
    String specialization;
    int fee;

    Doctor(int id, String name, String specialization, int fee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
    }

    public String toString() {
        return "Doctor ID: " + id + " | Name: " + name +
               " | Specialization: " + specialization + " | Fee: ₹" + fee;
    }
}

class Patient {
    int id;
    String name;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return "Patient ID: " + id + " | Name: " + name;
    }
}

class Appointment {
    int id;
    String patientName;
    String doctorName;
    LocalDate date;
    LocalTime time;
    int fee;
    State status;

    enum State {
        BOOKED,
        CANCELLED
    }

    Appointment(int id, String patientName, String doctorName,
                LocalDate date, LocalTime time, int fee, State status) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.fee = fee;
        this.status = status;
    }

    public String toString() {
        return "Appointment ID: " + id + " | Patient: " + patientName +
               " | Doctor: " + doctorName + " | Date: " + date +
               " | Time: " + time + " | Fee: ₹" + fee + " | Status: " + status;
    }
}

class Hospital {
    List<Doctor> doctors = new ArrayList<>();
    List<Patient> patients = new ArrayList<>();
    List<Appointment> appointments = new ArrayList<>();

    // Add a new doctor
    void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Doctor added successfully!");
    }

    // Display all doctors
    void displayDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }
        System.out.println("\n--- List of All Doctors ---");
        Consumer<List<Doctor>> display = list -> list.forEach(System.out::println);
        display.accept(doctors);
    }

    // Search doctors by specialization
    void searchDoctorBySpec(String specialization) {
        System.out.println("\n--- Doctors with specialization: " + specialization + " ---");
        boolean found = doctors.stream()
                .filter(d -> d.specialization.equalsIgnoreCase(specialization))
                .peek(d -> System.out.println(d))
                .anyMatch(d -> true);
        if (!found) {
            System.out.println("No doctor found with this specialization.");
        }
    }

    // Search a doctor by ID
    void searchDoctorById(int id) {
        System.out.println("\n--- Searching for Doctor ID: " + id + " ---");
        Optional<Doctor> foundDoctor = doctors.stream()
                .filter(d -> d.id == id)
                .findFirst();
        if (foundDoctor.isPresent()) {
            System.out.println(foundDoctor.get());
        } else {
            System.out.println("No doctor found with ID: " + id);
        }
    }

    // Add a new patient
    void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient added successfully!");
    }

    // Display all patients
    void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients available.");
            return;
        }
        System.out.println("\n--- List of All Patients ---");
        Consumer<List<Patient>> display = list -> list.forEach(System.out::println);
        display.accept(patients);
    }

    // Search a patient by ID
    void searchPatient(int patId) {
        System.out.println("\n--- Searching for Patient ID: " + patId + " ---");
        Optional<Patient> foundPatient = patients.stream()
                .filter(p -> p.id == patId)
                .findFirst();
        if (foundPatient.isPresent()) {
            System.out.println(foundPatient.get());
        } else {
            System.out.println("No patient found with ID: " + patId);
        }
    }

    // Book a new appointment
    void bookAppointment(Appointment a) {
        appointments.add(a);
        System.out.println("Appointment booked successfully!");
    }

    // Display all appointments
    void displayAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }
        System.out.println("\n--- List of All Appointments ---");
        Consumer<List<Appointment>> display = list -> list.forEach(System.out::println);
        display.accept(appointments);
    }

    // Cancel an appointment by ID
    void cancelAppointment(int id) {
        boolean found = false;
        for (Appointment a : appointments) {
            if (a.id == id) {
                a.status = Appointment.State.CANCELLED;
                System.out.println("Appointment ID: " + id + " has been cancelled.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No appointment found with ID: " + id);
        }
    }

    // Show doctors with fee greater than ₹600
    void feesGreater600() {
        System.out.println("\n--- Doctors with fee greater than ₹600 ---");
        boolean found = doctors.stream()
                .filter(d -> d.fee > 600)
                .peek(d -> System.out.println(d))
                .anyMatch(d -> true);
        if (!found) {
            System.out.println("No doctor has fee greater than ₹600.");
        }
    }

    // Sort doctors by fee from low to high
    void sortDoctorByFees() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors to sort.");
            return;
        }
        doctors.sort((a, b) -> Integer.compare(a.fee, b.fee));
        System.out.println("Doctors sorted by fee (low to high).");
        displayDoctors();
    }
}

public class Code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        int doctorIdCounter = 1;
        int patientIdCounter = 1;
        int appointmentIdCounter = 1;

        System.out.println("========================================");
        System.out.println("   SMART HOSPITAL MANAGEMENT SYSTEM   ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Add Doctor");
            System.out.println("2. Display All Doctors");
            System.out.println("3. Search Doctor by Specialization");
            System.out.println("4. Search Doctor by ID");
            System.out.println("5. Add Patient");
            System.out.println("6. Display All Patients");
            System.out.println("7. Search Patient by ID");
            System.out.println("8. Book Appointment");
            System.out.println("9. Display All Appointments");
            System.out.println("10. Cancel Appointment");
            System.out.println("11. Doctors with Fee Greater Than ₹600");
            System.out.println("12. Sort Doctors by Fee");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Enter doctor name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter specialization: ");
                    String spec = sc.nextLine();
                    System.out.print("Enter consultation fee: ");
                    int fee = sc.nextInt();
                    sc.nextLine();
                    Doctor d = new Doctor(doctorIdCounter++, name, spec, fee);
                    hospital.addDoctor(d);
                    break;
                }
                case 2:
                    hospital.displayDoctors();
                    break;
                case 3: {
                    System.out.print("Enter specialization to search: ");
                    String spec = sc.nextLine();
                    hospital.searchDoctorBySpec(spec);
                    break;
                }
                case 4: {
                    System.out.print("Enter doctor ID: ");
                    int id = sc.nextInt();
                    hospital.searchDoctorById(id);
                    break;
                }
                case 5: {
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();
                    Patient p = new Patient(patientIdCounter++, name);
                    hospital.addPatient(p);
                    break;
                }
                case 6:
                    hospital.displayPatients();
                    break;
                case 7: {
                    System.out.print("Enter patient ID: ");
                    int id = sc.nextInt();
                    hospital.searchPatient(id);
                    break;
                }
                case 8: {
                    System.out.print("Enter patient name: ");
                    String patientName = sc.nextLine();
                    System.out.print("Enter doctor name: ");
                    String doctorName = sc.nextLine();
                    System.out.print("Enter appointment date (YYYY-MM-DD): ");
                    String dateStr = sc.nextLine();
                    LocalDate date = LocalDate.parse(dateStr);
                    System.out.print("Enter appointment time (HH:MM): ");
                    String timeStr = sc.nextLine();
                    LocalTime time = LocalTime.parse(timeStr);

                    int fee = 0;
                    boolean docFound = false;
                    for (Doctor d : hospital.doctors) {
                        if (d.name.equalsIgnoreCase(doctorName)) {
                            fee = d.fee;
                            docFound = true;
                            break;
                        }
                    }

                    if (!docFound) {
                        System.out.println("Doctor not found. Appointment not booked.");
                        break;
                    }

                    Appointment a = new Appointment(appointmentIdCounter++,
                            patientName, doctorName, date, time, fee, Appointment.State.BOOKED);
                    hospital.bookAppointment(a);
                    break;
                }
                case 9:
                    hospital.displayAppointments();
                    break;
                case 10: {
                    System.out.print("Enter appointment ID to cancel: ");
                    int id = sc.nextInt();
                    hospital.cancelAppointment(id);
                    break;
                }
                case 11:
                    hospital.feesGreater600();
                    break;
                case 12:
                    hospital.sortDoctorByFees();
                    break;
                case 13:
                    running = false;
                    System.out.println("Thank you for using Smart Hospital Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        sc.close();
    }
}
