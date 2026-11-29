class Main {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();
        Patient p1 = new Patient(
            101, "Ravi", 25, "Fever", "Dr. Kumar", 500
        );

        Patient p2 = new Patient(
            102, "Priya", 30, "Diabetes", "Dr. Sharma", 800
        );

        Patient p3 = new Patient(
            103, "Kiran", 40, "Heart Problem", "Dr. Reddy", 1000
        );
        System.out.println("===== REGISTER PATIENTS =====");

        dao.addPatient(p1);
        dao.addPatient(p2);
        dao.addPatient(p3);
        System.out.println("\n===== ALL PATIENTS =====");
        dao.displayPatients();
        System.out.println("\n===== SEARCH PATIENT =====");

        dao.searchPatient(101);
        System.out.println("\n===== UPDATE DOCTOR =====");

        dao.updateDoctor(101, "Dr. Anil");
        System.out.println("\n===== UPDATED PATIENT =====");

        dao.searchPatient(101);
        System.out.println("\n===== DELETE PATIENT =====");

        dao.deletePatient(103);

        System.out.println("\n===== REMAINING PATIENTS =====");

        dao.displayPatients();
        System.out.println("\n===== METHOD OVERRIDING =====");

        Person person1 = new Patient(
            104, "Arun", 35, "Cold", "Dr. Kumar", 400
        );

        Person person2 = new Doctor(
            "Dr. Ramesh", 45, "Cardiologist"
        );

        person1.displayDetails();

        System.out.println();

        person2.displayDetails();
    }
}