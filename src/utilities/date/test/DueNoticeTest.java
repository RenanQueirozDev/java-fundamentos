package utilities.date.test;

import utilities.date.domain.DueNotice;

import java.time.LocalDate;

public class DueNoticeTest {

    public static void main(String[] args) {
        LocalDate januaryToday = LocalDate.of(2027, 1, 5);
        LocalDate januaryDueDate = LocalDate.of(2027, 1, 10);

        LocalDate monthChangeToday = LocalDate.of(2027, 1, 25);
        LocalDate monthChangeDueDate = LocalDate.of(2027, 2, 3);

        LocalDate sameDayToday = LocalDate.of(2027, 1, 10);
        LocalDate sameDayDueDate = LocalDate.of(2027, 1, 10);

        LocalDate yearChangeToday = LocalDate.of(2026, 12, 28);
        LocalDate yearChangeDueDate = LocalDate.of(2027, 1, 5);

        String januaryNotice = DueNotice.noticeFor(januaryToday, januaryDueDate);
        String monthChangeNotice = DueNotice.noticeFor(monthChangeToday, monthChangeDueDate);
        String sameDayNotice = DueNotice.noticeFor(sameDayToday, sameDayDueDate);
        String yearChangeNotice = DueNotice.noticeFor(yearChangeToday, yearChangeDueDate);

        System.out.println(januaryNotice);
        System.out.println(monthChangeNotice);
        System.out.println(sameDayNotice);
        System.out.println(yearChangeNotice);
    }
}