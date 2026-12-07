import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Scanner;

// Parent Class
class Person {

    private int id;
    private String name;
    private int age;
    private String gender;

    public Person(int id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

// Child Class
class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    public Doctor(int id, String name, int age, String gender,
                  String specialization, double consultationFee) {

        super(id, name, age, gender);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

// Child Class
class Patient extends Person {

    private String disease;

    public Patient(int id, String name, int age, String gender, String disease) {

        super(id, name, age, gender);

        this.disease = disease;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Disease: " + disease);
    }
}

// Appointment Class
class Appointment {

    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private LocalDate appointmentDate;
    private double consultationFee;

    public Appointment(int appointmentId, Doctor doctor,
                       Patient patient, LocalDate appointmentDate) {

        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.consultationFee = doctor.getConsultationFee();
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void displayAppointmentDetails() {

        System.out.println("\n========== APPOINTMENT DETAILS ==========");

        System.out.println("Appointment ID: " + appointmentId);

        System.out.println("\nDoctor Details:");
        doctor.displayDetails();

        System.out.println("\nPatient Details:");
        patient.displayDetails();

        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Consultation Fee: Rs." + consultationFee);

        System.out.println("=========================================");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Appointment> appointments = new ArrayList<>();

        Doctor d1 = new Doctor(101, "Ravi", 40, "Male",
                "Cardiologist", 800);

        Doctor d2 = new Doctor(102, "Priya", 35, "Female",
                "Dermatologist", 600);

        Patient p1 = new Patient(201, "Rahul", 25, "Male",
                "Heart Problem");

        Patient p2 = new Patient(202, "Sneha", 30, "Female",
                "Skin Allergy");

        System.out.println("===== HOSPITAL APPOINTMENT SYSTEM =====");

        System.out.println("\nAvailable Doctors:");
        System.out.println("1. Ravi - Cardiologist");
        System.out.println("2. Priya - Dermatologist");

        System.out.print("\nSelect Doctor (1 or 2): ");
        int choice = sc.nextInt();

        Doctor selectedDoctor;

        if (choice == 1) {
            selectedDoctor = d1;
        } else if (choice == 2) {
            selectedDoctor = d2;
        } else {
            System.out.println("Invalid Doctor Selection!");
            sc.close();
            return;
        }

        System.out.println("\nAvailable Patients:");
        System.out.println("1. Rahul");
        System.out.println("2. Sneha");

        System.out.print("\nSelect Patient (1 or 2): ");
        int patientChoice = sc.nextInt();

        Patient selectedPatient;

        if (patientChoice == 1) {
            selectedPatient = p1;
        } else if (patientChoice == 2) {
            selectedPatient = p2;
        } else {
            System.out.println("Invalid Patient Selection!");
            sc.close();
            return;
        }

        System.out.print("\nEnter Appointment Date (YYYY-MM-DD): ");
        String date = sc.next();

        LocalDate appointmentDate = LocalDate.parse(date);

        // Check Doctor Availability

        boolean isAvailable = true;

        for (Appointment a : appointments) {

            if (a.getDoctor().getId() == selectedDoctor.getId()
                    && a.getAppointmentDate().equals(appointmentDate)) {

                isAvailable = false;
                break;
            }
        }

        if (isAvailable) {

            Appointment appointment = new Appointment(
                    appointments.size() + 1,
                    selectedDoctor,
                    selectedPatient,
                    appointmentDate
            );

            appointments.add(appointment);

            System.out.println("\nAppointment Booked Successfully!");

            appointment.displayAppointmentDetails();

        } else {

            System.out.println("\nDoctor is not available on this date!");
        }

        // Display All Appointments

        System.out.println("\n===== ALL APPOINTMENTS =====");

        for (Appointment a : appointments) {
            a.displayAppointmentDetails();
        }

        sc.close();
    }
}
