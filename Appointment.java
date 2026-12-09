import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(int id, Patient patient, Doctor doctor, LocalDate date,
                          LocalTime time, AppointmentStatus status) {
    public Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(id, patient, doctor, date, time, newStatus);
    }
}
