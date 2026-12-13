package utilities.date.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DueNotice {
    private static final DateTimeFormatter BRAZILIAN_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String noticeFor(LocalDate today, LocalDate dueDate) {
        long daysLeft = ChronoUnit.DAYS.between(today, dueDate);
        String formattedDueDate = dueDate.format(BRAZILIAN_DATE);
        String notice = "Due on " + formattedDueDate + ", " + daysLeft + " days left";
        return notice;
    }
}