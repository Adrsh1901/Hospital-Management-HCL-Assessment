import java.util.Optional;

public class PatientService {
    public static void findPatient() {
        Optional<Patient> patient = HospitalData.findPatientById(ConsoleInput.readInt("Patient ID: "));
        patient.ifPresentOrElse(p -> System.out.println("Patient: " + p.name() + " (ID " + p.id() + ")"),
                () -> System.out.println("Patient ID was not found."));
    }
}
