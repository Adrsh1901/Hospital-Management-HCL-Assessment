import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class DoctorService {
    public static void showDoctors() {
        System.out.printf("%-6s %-15s %-18s %s%n", "ID", "Doctor", "Specialization", "Fee (Rs.)");
        HospitalData.DOCTORS.forEach(d -> System.out.printf("%-6d %-15s %-18s %d%n",
                d.id(), d.name(), d.specialization(), d.fee()));
        List<Doctor> higherFee = HospitalData.DOCTORS.stream().filter(d -> d.fee() > 600).toList();
        System.out.println("\nDoctors charging above Rs.600: " + higherFee.size());
        Function<Doctor, String> feeLabel = d -> d.name() + " - Rs." + d.fee();
        Consumer<Doctor> printFee = d -> System.out.println("  " + feeLabel.apply(d));
        HospitalData.DOCTORS.stream().sorted(Comparator.comparingInt(Doctor::fee)).forEach(printFee);
    }

    public static void searchDoctors() {
        String specialization = ConsoleInput.readLine("Specialization: ").strip();
        Predicate<Doctor> matches = d -> d.specialization().equalsIgnoreCase(specialization);
        List<Doctor> found = HospitalData.DOCTORS.stream().filter(matches).toList();
        if (found.isEmpty()) System.out.println("No doctor found for that specialization.");
        else found.forEach(DoctorService::printDoctor);
    }

    public static void printDoctor(Doctor d) {
        System.out.printf("%d | %s | %s | Rs.%d%n", d.id(), d.name(), d.specialization(), d.fee());
    }
}
