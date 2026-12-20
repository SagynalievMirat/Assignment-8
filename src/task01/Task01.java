package task01;

import java.util.Scanner;
import java.util.ArrayList;

public class Task01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            students.add(new Student(sc.next(), sc.next(), sc.nextInt()));
        }

        for (Student student : students) {
            if (student.grade > 75) {
                System.out.println(student.name + " " + student.surname + " " + student.grade);
            }
        }
    }
}

class Student {
    String name;
    String surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }
}
