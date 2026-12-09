import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleInput {
    private static final Scanner INPUT = new Scanner(System.in);

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine();
    }

    public static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt).strip();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) { System.out.println("Please enter a whole number."); }
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            try { return LocalDate.parse(readLine(prompt).strip()); }
            catch (DateTimeParseException e) { System.out.println("Use the date format yyyy-MM-dd."); }
        }
    }

    public static LocalTime readTime(String prompt) {
        while (true) {
            try { return LocalTime.parse(readLine(prompt).strip()); }
            catch (DateTimeParseException e) { System.out.println("Use the time format HH:mm (24-hour clock)."); }
        }
    }
}
