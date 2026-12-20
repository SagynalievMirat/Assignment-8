package task07;

import java.util.Scanner;
import java.util.Locale;

public class Task07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Student student = new Student(sc.next(), sc.nextInt(),
                    sc.nextInt(), sc.nextInt());

            if (student.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n",
                        student.name, student.average());
            }
        }
    }
}

class Student {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    Student(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}
