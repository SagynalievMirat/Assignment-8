package task08;

import java.util.Scanner;

public class Task08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n1 = sc.nextLong();
        long d1 = sc.nextLong();
        long n2 = sc.nextLong();
        long d2 = sc.nextLong();

        if (d1 == 0 || d2 == 0) {
            System.out.println("Error: denominator cannot be zero.");
            return;
        }

        Fraction f1 = new Fraction(n1, d1);
        Fraction f2 = new Fraction(n2, d2);
        System.out.println(f1.add(f2));
    }
}

class Fraction {
    long numerator;
    long denominator;

    Fraction(long numerator, long denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
        reduce();
    }

    Fraction add(Fraction other) {
        long n = numerator * other.denominator + other.numerator * denominator;
        long d = denominator * other.denominator;
        return new Fraction(n, d);
    }

    private long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private void reduce() {
        long divisor = gcd(numerator, denominator);
        numerator /= divisor;
        denominator /= divisor;

        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}
