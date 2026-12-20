package task10;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            // All words before the author and year form the title.
            String title = "";
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) {
                    title += " ";
                }
                title += parts[j];
            }

            Book book = new Book(title, author, year);
            if (book.year > 2000) {
                System.out.println(book);
            }
        }
    }
}

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return title + " " + author + " " + year;
    }
}
