import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class AppointmentService {
    public static void bookAppointment() {
        System.out.println("\n========== BOOK APPOINTMENT ==========");
        Optional<Patient> patient = HospitalData.findPatientById(ConsoleInput.readInt("Patient ID: "));
        if (patient.isEmpty()) { System.out.println("Patient ID was not found. Please check the ID and try again."); return; }
        Optional<Doctor> doctor = HospitalData.findDoctorById(ConsoleInput.readInt("Doctor ID: "));
        if (doctor.isEmpty()) { System.out.println("Doctor ID was not found. Please check the ID and try again."); return; }

        LocalDate date = ConsoleInput.readDate("Date (yyyy-MM-dd): ");
        LocalTime time = ConsoleInput.readTime("Time (HH:mm): ");
        boolean slotTaken = HospitalData.APPOINTMENTS.stream().anyMatch(a -> a.doctor().id() == doctor.get().id()
                && a.date().equals(date) && a.time().equals(time) && a.status() instanceof Booked);
        if (slotTaken) { System.out.println("That doctor already has a booking at this date and time."); return; }

        Appointment appointment = new Appointment(HospitalData.nextAppointmentId++, patient.get(), doctor.get(),
                date, time, new Booked());
        HospitalData.APPOINTMENTS.add(appointment);
        System.out.println("\n========== CONFIRMATION ==========");
        printAppointment(appointment);
        System.out.println("Appointment booked successfully.");
    }

    public static void showAppointments() {
        if (HospitalData.APPOINTMENTS.isEmpty()) { System.out.println("There are no appointments yet."); return; }
        HospitalData.APPOINTMENTS.stream().sorted(Comparator.comparing(Appointment::date).thenComparing(Appointment::time))
                .forEach(AppointmentService::printAppointment);
    }

    public static void searchAppointment() {
        Optional<Appointment> appointment = HospitalData.findAppointmentById(ConsoleInput.readInt("Appointment ID: "));
        appointment.ifPresentOrElse(AppointmentService::printAppointment,
                () -> System.out.println("Appointment ID was not found."));
    }

    public static void cancelAppointment() {
        Optional<Appointment> found = HospitalData.findAppointmentById(ConsoleInput.readInt("Appointment ID to cancel: "));
        if (found.isEmpty()) { System.out.println("Appointment ID was not found."); return; }
        Appointment old = found.get();
        if (old.status() instanceof Cancelled) { System.out.println("This appointment is already cancelled."); return; }
        HospitalData.APPOINTMENTS.set(HospitalData.APPOINTMENTS.indexOf(old), old.withStatus(new Cancelled()));
        System.out.println("Appointment " + old.id() + " has been cancelled.");
    }

    public static void showTodaysAppointments() {
        Supplier<LocalDate> todayDate = LocalDate::now;
        List<Appointment> todaysAppointments = HospitalData.APPOINTMENTS.stream()
                .filter(a -> a.date().equals(todayDate.get())).toList();
        if (todaysAppointments.isEmpty()) System.out.println("No appointments are scheduled for today.");
        else todaysAppointments.forEach(AppointmentService::printAppointment);
    }

    public static void printAppointment(Appointment a) {
        String status = switch (a.status()) {
            case Booked ignored -> "BOOKED";
            case Cancelled ignored -> "CANCELLED";
        };
        System.out.printf("ID: %d | Patient: %s | Doctor: %s | Date: %s | Time: %s | Fee: Rs.%d | Status: %s%n",
                a.id(), a.patient().name(), a.doctor().name(), a.date(),
                a.time().format(DateTimeFormatter.ofPattern("hh:mm a")), a.doctor().fee(), status);
    }
}
