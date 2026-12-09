import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class ReportService {
    public static void generateReport() {
        HospitalStats stats = calculateStats();
        printReport(stats);
    }

    public static void generateAsyncReport() {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            Callable<HospitalStats> appointmentTask = ReportService::calculateStats;
            Callable<Integer> revenueTask = ReportService::calculateRevenue;
            CompletableFuture<HospitalStats> statsFuture = CompletableFuture.supplyAsync(() -> {
                try { return appointmentTask.call(); }
                catch (Exception e) { throw new RuntimeException(e); }
            }, executor);
            CompletableFuture<Integer> revenueFuture = CompletableFuture.supplyAsync(() -> {
                try { return revenueTask.call(); }
                catch (Exception e) { throw new RuntimeException(e); }
            }, executor);
            statsFuture.thenCombine(revenueFuture, (stats, revenue) ->
                    new HospitalStats(stats.total(), stats.booked(), stats.cancelled(), revenue, stats.byDoctor()))
                    .thenAccept(stats -> {
                        System.out.println("\nAsync report ready:");
                        printReport(stats);
                    }).join();
        } catch (RuntimeException e) {
            System.out.println("The report could not be generated: " + e.getMessage());
        } finally { executor.shutdown(); }
    }

    public static HospitalStats calculateStats() {
        long booked = HospitalData.APPOINTMENTS.stream().filter(a -> a.status() instanceof Booked).count();
        long cancelled = HospitalData.APPOINTMENTS.stream().filter(a -> a.status() instanceof Cancelled).count();
        Map<String, Long> byDoctor = HospitalData.APPOINTMENTS.stream().filter(a -> a.status() instanceof Booked)
                .collect(Collectors.groupingBy(a -> a.doctor().name(), Collectors.counting()));
        return new HospitalStats(HospitalData.APPOINTMENTS.size(), booked, cancelled, calculateRevenue(), byDoctor);
    }

    public static int calculateRevenue() {
        return HospitalData.APPOINTMENTS.stream().filter(a -> a.status() instanceof Booked)
                .mapToInt(a -> a.doctor().fee()).sum();
    }

    public static void printReport(HospitalStats stats) {
        System.out.println("\n========== HOSPITAL REPORT ==========");
        System.out.println("Total appointments : " + stats.total());
        System.out.println("Booked             : " + stats.booked());
        System.out.println("Cancelled          : " + stats.cancelled());
        System.out.println("Total revenue      : Rs." + stats.revenue());
        System.out.println("Doctor-wise bookings:");
        if (stats.byDoctor().isEmpty()) System.out.println("  No booked appointments yet.");
        else stats.byDoctor().entrySet().stream().sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println("  " + e.getKey() + " : " + e.getValue()));
        stats.byDoctor().entrySet().stream().max(Map.Entry.comparingByValue())
                .ifPresent(e -> System.out.println("Most appointments: " + e.getKey() + " (" + e.getValue() + ")"));
        System.out.println("Report generated successfully.");
    }
}
