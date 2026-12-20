package task11;

import java.time.LocalDate;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Enter four dates: first, second, invalid example, and update.
        // Each date is entered as day month year.
        Date first = readDate(sc);
        Date second = readDate(sc);
        Date invalid = readDate(sc);

        System.out.print("First date: ");
        first.printDate();
        System.out.print("Second date: ");
        second.printDate();

        System.out.print("Invalid date test: ");
        invalid.printDate();

        if (first.isValidDate() && second.isValidDate()) {
            System.out.println("Day of week: " + first.getDayOfWeek());
            System.out.println("Difference: " + first.calculateDifference(second) + " days");
        } else {
            System.out.println("Error: cannot calculate using invalid dates.");
        }

        Date update = readDate(sc);
        System.out.println("Updating first date:");
        first.updateDate(update.day, update.month, update.year);
        first.printDate();

        ArrayList<Date> dates = new ArrayList<>();
        if (first.isValidDate()) dates.add(first);
        if (second.isValidDate()) dates.add(second);
        if (invalid.isValidDate()) dates.add(invalid);

        Collections.sort(dates);
        System.out.println("Sorted dates:");
        for (Date date : dates) {
            date.printDate();
        }
    }

    static Date readDate(Scanner sc) {
        if (!sc.hasNextLine()) {
            return new Date(0, 0, 0);
        }
        String[] parts = sc.nextLine().trim().split("\\s+");
        try {
            if (parts.length != 3) {
                return new Date(0, 0, 0);
            }
            return new Date(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]));
        } catch (NumberFormatException e) {
            return new Date(0, 0, 0);
        }
    }
}

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isValidDate() {
        if (year < 1 || year > 9999) {
            return false;
        }

        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (DateTimeException e) {
            return false;
        }
    }

    void updateDate(int d, int m, int y) {
        Date newDate = new Date(d, m, y);
        if (newDate.isValidDate()) {
            day = d;
            month = m;
            year = y;
        } else {
            System.out.println("Error: invalid date. Date was not changed.");
        }
    }

    private LocalDate toLocalDate() {
        return LocalDate.of(year, month, day);
    }

    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid date";
        }
        return toLocalDate().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }

    long calculateDifference(Date otherDate) {
        if (!isValidDate() || !otherDate.isValidDate()) {
            throw new IllegalArgumentException("Invalid date");
        }
        return Math.abs(ChronoUnit.DAYS.between(toLocalDate(), otherDate.toLocalDate()));
    }

    void printDate() {
        if (!isValidDate()) {
            System.out.println("Error: invalid date.");
            return;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
        System.out.println(toLocalDate().format(formatter));
    }

    @Override
    public int compareTo(Date other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }
        if (month != other.month) {
            return Integer.compare(month, other.month);
        }
        return Integer.compare(day, other.day);
    }
}
