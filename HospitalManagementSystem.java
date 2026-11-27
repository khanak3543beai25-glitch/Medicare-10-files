package medicare;

import java.util.Scanner;

public class HospitalManagementSystem {
    public void start() {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);

        PatientRepository patientRepo = new PatientRepository();
        DoctorRepository doctorRepo = new DoctorRepository();
        AppointmentRepository appointmentRepo = new AppointmentRepository();
        HospitalRepository hospitalRepo = new HospitalRepository();
        PharmacyRepository pharmacyRepo = new PharmacyRepository();
        BillingRepository billingRepo = new BillingRepository();

        PatientService patientService = new PatientService(patientRepo);
        DoctorService doctorService = new DoctorService(doctorRepo);
        AppointmentService appointmentService =
                new AppointmentService(appointmentRepo, patientService, doctorService);
        PharmacyService pharmacyService = new PharmacyService(pharmacyRepo);
        BillingService billingService = new BillingService(billingRepo, patientService);
        ReportService reportService =
                new ReportService(patientService, doctorService, appointmentService, billingService);

        // Load sample records so the menus are not empty when the project starts.
        loadSampleData(patientService, doctorService, appointmentService, pharmacyService, billingService);

        MainMenu menu = new MainMenu(input,
                new PatientMenu(input, patientService),
                new ClinicalMenu(input, doctorService, appointmentService),
                pharmacyService, billingService, reportService);

        menu.show();
        scanner.close();
    }

    private void loadSampleData(PatientService patients,
                                DoctorService doctors,
                                AppointmentService appointments,
                                PharmacyService pharmacy,
                                BillingService billing) {

        // Sample patients
        Patient p1 = patients.register("Aarav Sharma", "9876543210", 28, "Male", "Fever");
        Patient p2 = patients.register("Priya Verma", "9876501234", 34, "Female", "Migraine");
        Patient p3 = patients.register("Rohan Singh", "9812345670", 45, "Male", "High blood pressure");
        Patient p4 = patients.register("Simran Kaur", "9898765432", 22, "Female", "Seasonal allergy");
        Patient p5 = patients.register("Aditya Gupta", "9765432109", 51, "Male", "Diabetes follow-up");
        Patient p6 = patients.register("Meera Patel", "9123456780", 39, "Female", "Stomach infection");

        // Sample doctors
        Doctor d1 = doctors.add("Ananya Mehta", "9811100001", "General Physician", 500);
        Doctor d2 = doctors.add("Rajiv Malhotra", "9811100002", "Cardiologist", 800);
        Doctor d3 = doctors.add("Neha Kapoor", "9811100003", "Neurologist", 750);
        Doctor d4 = doctors.add("Arjun Rao", "9811100004", "Dermatologist", 600);

        // Sample appointments use existing patient and doctor IDs.
        appointments.book(p1.getId(), d1.getId(), "26-11-2026", "10:00 AM");
        appointments.book(p2.getId(), d3.getId(), "26-11-2026", "11:30 AM");
        appointments.book(p3.getId(), d2.getId(), "27-11-2026", "09:30 AM");
        appointments.book(p4.getId(), d4.getId(), "27-11-2026", "12:00 PM");

        // Sample pharmacy stock
        pharmacy.add("Paracetamol 500mg", 20, 100);
        pharmacy.add("Cetirizine 10mg", 35, 60);
        pharmacy.add("Omeprazole 20mg", 55, 45);
        pharmacy.add("Metformin 500mg", 40, 80);
        pharmacy.add("ORS Sachet", 22, 75);

        // Sample bills; two are paid and one remains pending.
        Bill b1 = billing.create(p1.getId(), "Consultation and medicines", 1500);
        Bill b2 = billing.create(p2.getId(), "Neurology consultation", 1200);
        billing.create(p3.getId(), "Cardiology consultation", 1800);

        billing.pay(b1.getId(), 1500, "UPI", "26-11-2026");
        billing.pay(b2.getId(), 1200, "Cash", "26-11-2026");
    }
}
