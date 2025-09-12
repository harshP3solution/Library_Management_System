package FineCalculation;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class FineCalculator {

    public static int calculateFine(String issuedDateStr, String returnedDateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Parse strings to LocalDate
        LocalDate issuedDate = LocalDate.parse(issuedDateStr, formatter);
        LocalDate returnedDate = LocalDate.parse(returnedDateStr, formatter);

        // Define allowed borrowing period (e.g., 14 days)
        int allowedDays = 3;
        LocalDate dueDate = issuedDate.plusDays(allowedDays);

        // If returned on or before due date, no fine
        if (!returnedDate.isAfter(dueDate)) {
            return 0;
        }

        // Calculate days late
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnedDate);

        // Fine per day (e.g., ₹10)
        int finePerDay = 5;

        return (int) daysLate * finePerDay;
    }
}
