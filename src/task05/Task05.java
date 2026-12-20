package task05;

import java.util.Scanner;

public class Task05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("001", sc.nextInt());
        sc.nextLine();

        // Read operations until a blank line or end of input.
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }

            Scanner operation = new Scanner(line);
            String action = operation.next();
            int amount = operation.nextInt();

            if (action.equals("deposit")) {
                account.deposit(amount);
            } else if (action.equals("withdraw")) {
                account.withdraw(amount);
            }
            operation.close();
        }

        System.out.println(account.balance);
    }
}

class BankAccount {
    String accountNumber;
    int balance;

    BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }
}
