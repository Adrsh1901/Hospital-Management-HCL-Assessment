import java.util.Map;

public record HospitalStats(long total, long booked, long cancelled, int revenue,
                            Map<String, Long> byDoctor) { }
