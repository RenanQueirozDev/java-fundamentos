package utilities.date.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ChargeReminder {
   private static final LocalTime REMINDER_TIME = LocalTime.of(9,0);
   private static final int DAYS_AFTER_DUE_DATE = 1;

    public static LocalDateTime reminderFor(LocalDate dueDate) {
        final LocalDate reminderDay = dueDate.plusDays(DAYS_AFTER_DUE_DATE);
        final LocalDateTime reminderDate = LocalDateTime.of(reminderDay, REMINDER_TIME);
        return reminderDate;
    }
}
