import java.util.ArrayList;
class Doctor {
    int doctorId;
    String name;
    String specialization;
    String availability;
    ArrayList<Patient> patients;

    Doctor(int doctorId, String name, String specialization, String availability) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.availability = availability;
        this.patients = new ArrayList<>();
    }

    void showDetails() {
        System.out.println("Doctor ID: " + doctorId + ", Name: " + name + ", Specialization: " + specialization + ", Availability: " + availability);
        System.out.print("Patients: ");
        for (Patient p : patients) {
            System.out.print(p.name + " ");
        }
        System.out.println();
    }

    void addPatient(Patient p) {
        patients.add(p);
        p.assignDoctor(this);
    }
}

class Patient {
    int patientId;
    String name;
    int age;
    String gender;
    String disease;
    Doctor assignedDoctor;
    String admitStatus;

    Patient(int patientId, String name, int age, String gender, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.admitStatus = "Not Admitted";
    }

    void assignDoctor(Doctor d) {
        this.assignedDoctor = d;
        this.admitStatus = "Admitted";
    }

    void showDetails() {
        System.out.println("Patient ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Disease: " + disease);
        if (assignedDoctor != null) {
            System.out.println("Assigned Doctor: " + assignedDoctor.name);
        }
        System.out.println("Status: " + admitStatus);
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Doctor doc1 = new Doctor(101, "Dr. Smith", "Cardiologist", "Morning");
        Doctor doc2 = new Doctor(102, "Dr. Johnson", "Neurologist", "Evening");
        Doctor doc3 = new Doctor(103, "Dr. Walter", "Dermatalogist", "Morning");
        Doctor doc4 = new Doctor(104, "Dr. Roy", "General Physician", "Evening");

        Patient pat1 = new Patient(201, "John Doe", 45, "Male", "Heart Disease");
        Patient pat2 = new Patient(202, "Jane Roe", 30, "Female", "Migraine");
        Patient pat3 = new Patient(203, "Vineet", 37, "Male", "Allergy");
        Patient pat4 = new Patient(204, "Vinisha", 28, "Female", "Fever");

        doc1.addPatient(pat1);
        doc2.addPatient(pat2);
        doc3.addPatient(pat3);
        doc4.addPatient(pat4);

        doc1.showDetails();
        doc2.showDetails();
        doc3.showDetails();
        doc4.showDetails();
        pat1.showDetails();
        pat2.showDetails();
        pat3.showDetails();
        pat4.showDetails();
    }
}