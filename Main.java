public class Main {
    public static void main(String[] args) {
        System.out.println("Hospital Appointment Management");
        System.out.println("A small console system for the front desk.\n");
        boolean running = true;
        while (running) {
            printMenu();
            switch (ConsoleInput.readInt("Enter your choice: ")) {
                case 1 -> DoctorService.showDoctors();
                case 2 -> DoctorService.searchDoctors();
                case 3 -> PatientService.findPatient();
                case 4 -> AppointmentService.bookAppointment();
                case 5 -> AppointmentService.showAppointments();
                case 6 -> AppointmentService.searchAppointment();
                case 7 -> AppointmentService.cancelAppointment();
                case 8 -> AppointmentService.showTodaysAppointments();
                case 9 -> ReportService.generateReport();
                case 10 -> ReportService.generateAsyncReport();
                case 11 -> { running = false; System.out.println("Goodbye."); }
                default -> System.out.println("Please choose a number from 1 to 11.");
            }
            if (running) System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("""
                ------------------------------
                1. Display all doctors
                2. Search doctor by specialization
                3. Search patient by ID
                4. Book appointment
                5. Display all appointments
                6. Search appointment by ID
                7. Cancel appointment
                8. Display today's appointments
                9. Generate hospital report
                10. Generate async report
                11. Exit
                ------------------------------""");
    }
}
