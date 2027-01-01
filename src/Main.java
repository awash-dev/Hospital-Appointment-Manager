import model.Appointment;
import model.Doctor;
import model.Patient;
import model.Schedule;
import service.HospitalService;
import exception.HospitalException;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Main entry point for the Hospital Appointment Manager (Phase 5).
 * <p>
 * Provides a terminal-based interactive menu connecting all HospitalService
 * operations. Uses Scanner for input, loops and switch statements for menu
 * navigation, and try-catch blocks for error handling.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final HospitalService service = new HospitalService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");
            String choice = readLine();

            try {
                switch (choice) {
                    case "1":
                        registerPatientMenu();
                        break;
                    case "2":
                        registerDoctorMenu();
                        break;
                    case "3":
                        addScheduleMenu();
                        break;
                    case "4":
                        service.viewAllPatients();
                        break;
                    case "5":
                        service.viewAllDoctors();
                        break;
                    case "6":
                        searchPatientMenu();
                        break;
                    case "7":
                        searchDoctorMenu();
                        break;
                    case "8":
                        viewDoctorSchedulesMenu();
                        break;
                    case "9":
                        bookAppointmentMenu();
                        break;
                    case "10":
                        cancelAppointmentMenu();
                        break;
                    case "11":
                        rescheduleAppointmentMenu();
                        break;
                    case "12":
                        service.viewAllAppointments();
                        break;
                    case "13":
                        searchAppointmentMenu();
                        break;
                    case "0":
                        running = false;
                        System.out.println("\nThank you for using Hospital Appointment Manager. Goodbye!");
                        break;
                    default:
                        System.out.println("\nInvalid selection. Please enter a number between 0 and 13.");
                        break;
                }
            } catch (HospitalException e) {
                System.out.println("\nError: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\nUnexpected error: " + e.getMessage());
            }

            if (running) {
                System.out.println("\nPress Enter to return to the main menu...");
                readLine();
            }
        }
    }

    /**
     * Displays the main application menu.
     */
    private static void displayMenu() {
        clearScreen();
        System.out.println("=====================================");
        System.out.println("    HOSPITAL APPOINTMENT MANAGER");
        System.out.println("=====================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Register Doctor");
        System.out.println("3. Add Doctor Schedule");
        System.out.println("4. View All Patients");
        System.out.println("5. View All Doctors");
        System.out.println("6. Search Patient");
        System.out.println("7. Search Doctor");
        System.out.println("8. View Doctor Schedules");
        System.out.println("9. Book Appointment");
        System.out.println("10. Cancel Appointment");
        System.out.println("11. Reschedule Appointment");
        System.out.println("12. View All Appointments");
        System.out.println("13. Search Appointment");
        System.out.println("0. Exit");
        System.out.println("=====================================");
    }

    // ==================== Menu Option Handlers ====================

    private static void registerPatientMenu() throws HospitalException {
        System.out.println("\n--- Register Patient ---");
        System.out.print("Patient ID: ");
        String id = readLine();
        System.out.print("Name: ");
        String name = readLine();
        System.out.print("Phone: ");
        String phone = readLine();
        System.out.print("Age: ");
        String ageStr = readLine();
        System.out.print("Gender: ");
        String gender = readLine();
        System.out.print("Medical History: ");
        String history = readLine();

        int age;
        try {
            age = Integer.parseInt(ageStr.trim());
        } catch (NumberFormatException e) {
            throw new HospitalException("Invalid age. Please enter a whole number.");
        }

        Patient patient = new Patient(id, name, phone, age, gender, history);
        service.registerPatient(patient);
    }

    private static void registerDoctorMenu() throws HospitalException {
        System.out.println("\n--- Register Doctor ---");
        System.out.print("Doctor ID: ");
        String id = readLine();
        System.out.print("Name: ");
        String name = readLine();
        System.out.print("Phone: ");
        String phone = readLine();
        System.out.print("Specialization: ");
        String spec = readLine();
        System.out.print("Qualification: ");
        String qual = readLine();
        System.out.print("Experience (years): ");
        String expStr = readLine();

        int exp;
        try {
            exp = Integer.parseInt(expStr.trim());
        } catch (NumberFormatException e) {
            throw new HospitalException("Invalid experience. Please enter a whole number.");
        }

        Doctor doctor = new Doctor(id, name, phone, spec, qual, exp);
        service.registerDoctor(doctor);
    }

    private static void addScheduleMenu() throws HospitalException {
        System.out.println("\n--- Add Doctor Schedule ---");
        System.out.print("Schedule ID: ");
        String scheduleId = readLine();
        System.out.print("Doctor ID: ");
        String doctorId = readLine();
        System.out.print("Date (yyyy-MM-dd): ");
        String date = readLine();
        System.out.print("Start Time (HH:mm): ");
        String start = readLine();
        System.out.print("End Time (HH:mm): ");
        String end = readLine();

        service.addDoctorSchedule(scheduleId, doctorId, date, start, end);
    }

    private static void searchPatientMenu() throws HospitalException {
        System.out.println("\n--- Search Patient ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Choice: ");
        String sub = readLine();

        switch (sub) {
            case "1":
                System.out.print("Patient ID: ");
                String id = readLine();
                Patient p = service.searchPatientById(id);
                p.displayDetails();
                break;
            case "2":
                System.out.print("Name keyword: ");
                String name = readLine();
                Patient[] results = service.searchPatientByName(name);
                if (results.length == 0) {
                    System.out.println("No matching patients found.");
                } else {
                    System.out.println("\n--- Search Results ---");
                    for (Patient patient : results) {
                        if (patient != null) {
                            patient.displayDetails();
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }

    private static void searchDoctorMenu() throws HospitalException {
        System.out.println("\n--- Search Doctor ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Specialization");
        System.out.print("Choice: ");
        String sub = readLine();

        switch (sub) {
            case "1":
                System.out.print("Doctor ID: ");
                String id = readLine();
                Doctor d = service.searchDoctorById(id);
                d.displayDetails();
                break;
            case "2":
                System.out.print("Name keyword: ");
                String name = readLine();
                Doctor[] results = service.searchDoctorByName(name);
                if (results.length == 0) {
                    System.out.println("No matching doctors found.");
                } else {
                    System.out.println("\n--- Search Results ---");
                    for (Doctor doctor : results) {
                        if (doctor != null) {
                            doctor.displayDetails();
                        }
                    }
                }
                break;
            case "3":
                System.out.print("Specialization keyword: ");
                String spec = readLine();
                Doctor[] specResults = service.searchDoctorBySpecialization(spec);
                if (specResults.length == 0) {
                    System.out.println("No matching doctors found.");
                } else {
                    System.out.println("\n--- Search Results ---");
                    for (Doctor doctor : specResults) {
                        if (doctor != null) {
                            doctor.displayDetails();
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }

    private static void viewDoctorSchedulesMenu() throws HospitalException {
        System.out.println("\n--- View Doctor Schedules ---");
        System.out.print("Doctor ID: ");
        String doctorId = readLine();
        service.viewSchedulesByDoctor(doctorId);
    }

    private static void bookAppointmentMenu() throws HospitalException {
        System.out.println("\n--- Book Appointment ---");
        System.out.print("Appointment ID: ");
        String appointmentId = readLine();
        System.out.print("Patient ID: ");
        String patientId = readLine();
        System.out.print("Doctor ID: ");
        String doctorId = readLine();
        System.out.print("Schedule ID: ");
        String scheduleId = readLine();

        service.bookAppointment(appointmentId, patientId, doctorId, scheduleId);
    }

    private static void cancelAppointmentMenu() throws HospitalException {
        System.out.println("\n--- Cancel Appointment ---");
        System.out.print("Appointment ID: ");
        String appointmentId = readLine();
        service.cancelAppointment(appointmentId);
    }

    private static void rescheduleAppointmentMenu() throws HospitalException {
        System.out.println("\n--- Reschedule Appointment ---");
        System.out.print("Appointment ID: ");
        String appointmentId = readLine();
        System.out.print("New Schedule ID: ");
        String newScheduleId = readLine();
        service.rescheduleAppointment(appointmentId, newScheduleId);
    }

    private static void searchAppointmentMenu() throws HospitalException {
        System.out.println("\n--- Search Appointment ---");
        System.out.println("1. Search by ID");
        System.out.println("2. View by Patient");
        System.out.println("3. View by Doctor");
        System.out.print("Choice: ");
        String sub = readLine();

        switch (sub) {
            case "1":
                System.out.print("Appointment ID: ");
                String id = readLine();
                Appointment ap = service.searchAppointmentById(id);
                ap.displayDetails();
                break;
            case "2":
                System.out.print("Patient ID: ");
                String patientId = readLine();
                service.viewAppointmentsByPatient(patientId);
                break;
            case "3":
                System.out.print("Doctor ID: ");
                String doctorId = readLine();
                service.viewAppointmentsByDoctor(doctorId);
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }

    // ==================== Utility Methods ====================

    /**
     * Reads a line of input from the user.
     */
    private static String readLine() {
        return scanner.nextLine();
    }

    /**
     * Attempts to clear the console screen (best-effort, platform dependent).
     */
    private static void clearScreen() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception ignored) {
            // Ignore if clearing the screen is not supported
        }
    }
}
