package task09;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class Task09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int n = sc.nextInt();
        ArrayList<Employee> employees = new ArrayList<>();
        double sum = 0;

        for (int i = 0; i < n; i++) {
            Employee employee = new Employee(sc.next(), sc.nextDouble());
            employees.add(employee);
            sum += employee.salary;
        }

        if (n == 0) {
            return;
        }

        double average = sum / n;
        for (Employee employee : employees) {
            if (employee.salary > average) {
                System.out.println(employee.name);
            }
        }
    }
}

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
