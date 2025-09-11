package FineCalculation;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {
    private static final int ALLOWED_DAYS = 3;
    private static final int FINE_PER_DAY = 5;

    public static int calculateFine(LocalDate issuedDate, LocalDate returnedDate) {
        long daysBetween = ChronoUnit.DAYS.between(issuedDate, returnedDate);

        if (daysBetween > ALLOWED_DAYS) {
            return (int) ((daysBetween - ALLOWED_DAYS) * FINE_PER_DAY);
        } else {
            return 0;
        }
    }
}
