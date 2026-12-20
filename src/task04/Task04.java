package task04;

import java.util.Scanner;
import java.util.ArrayList;

public class Task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Temperature> records = new ArrayList<>();
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            Temperature t = new Temperature(sc.next(), sc.nextInt());
            records.add(t);

            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}
