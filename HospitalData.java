import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HospitalData {
    static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700));
    static final List<Patient> PATIENTS = List.of(
            new Patient(201, "Rahul Sharma"),
            new Patient(202, "Asha Patel"),
            new Patient(203, "Vikram Singh"),
            new Patient(204, "Meera Nair"));
    static final List<Appointment> APPOINTMENTS = new ArrayList<>();
    static int nextAppointmentId = 5001;

    static Optional<Doctor> findDoctorById(int id) {
        return HospitalData.DOCTORS.stream().filter(d -> d.id() == id).findFirst();
    }

    static Optional<Patient> findPatientById(int id) {
        return HospitalData.PATIENTS.stream().filter(p -> p.id() == id).findFirst();
    }

    static Optional<Appointment> findAppointmentById(int id) {
        return HospitalData.APPOINTMENTS.stream().filter(a -> a.id() == id).findFirst();
    }
}
