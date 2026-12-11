package utilities.date.test;

import utilities.date.domain.ChargeReminder;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ChargeReminderTest {

    public static void main(String[] args) {
        LocalDate januaryDueDate = LocalDate.of(2027, 1, 10);
        LocalDate februaryDueDate = LocalDate.of(2027, 2, 20);
        LocalDate lastDayOfMonthDueDate = LocalDate.of(2027, 1, 31);
        LocalDate lastDayOfYearDueDate = LocalDate.of(2027, 12, 31);

        LocalDateTime januaryReminder = ChargeReminder.reminderFor(januaryDueDate);
        LocalDateTime februaryReminder = ChargeReminder.reminderFor(februaryDueDate);
        LocalDateTime lastDayOfMonthReminder = ChargeReminder.reminderFor(lastDayOfMonthDueDate);
        LocalDateTime lastDayOfYearReminder = ChargeReminder.reminderFor(lastDayOfYearDueDate);

        System.out.println(januaryReminder);
        System.out.println(februaryReminder);
        System.out.println(lastDayOfMonthReminder);
        System.out.println(lastDayOfYearReminder);
    }
}