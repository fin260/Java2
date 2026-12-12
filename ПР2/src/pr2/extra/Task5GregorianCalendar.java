package pr2.extra;

import java.util.Calendar;
import java.util.GregorianCalendar;

/** Дополнительное задание 5: текущая дата и дата по миллисекундам эпохи. */
public final class Task5GregorianCalendar {
    public static void main(String[] args) {
        GregorianCalendar calendar = new GregorianCalendar();
        print("Текущая дата", calendar);
        calendar.setTimeInMillis(1_234_567_898_765L);
        print("Дата для 1234567898765L", calendar);
    }

    private static void print(String title, GregorianCalendar calendar) {
        System.out.printf("%s: %04d-%02d-%02d%n", title,
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH) + 1,
                calendar.get(Calendar.DAY_OF_MONTH));
    }
}
