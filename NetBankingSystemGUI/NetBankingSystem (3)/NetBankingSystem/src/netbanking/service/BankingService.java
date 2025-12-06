package netbanking.service;

import java.util.Scanner;
import netbanking.model.Clients;
import netbanking.model.BankAccount;

public class BankingService {

    private static Scanner sc = new Scanner(System.in);

    // select one account for transaction
    private static BankAccount selectAccount(Clients user) {
        System.out.println("\nSelect Bank Account:");
        for (int i = 0; i < user.getAccounts().size(); i++) {
            BankAccount acc = user.getAccounts().get(i);
            System.out.println((i + 1) + ". " + acc.getBankName() + " | " + acc.getAccountNumber());
        }
        System.out.print("Choose: ");
        int ch = sc.nextInt();
        sc.nextLine();
        return user.getAccounts().get(ch - 1);
    }

    public static void viewBalance(Clients user) {
        BankAccount acc = selectAccount(user);
        System.out.println("Available Balance: ₹" + acc.getBalance());
    }

    public static void deposit(Clients user) {
        BankAccount acc = selectAccount(user);
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        acc.setBalance(acc.getBalance() + amt);
        System.out.println("Amount Deposited Successfully!");
    }

    public static void withdraw(Clients user) {
        BankAccount acc = selectAccount(user);
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        if (amt > acc.getBalance()) {
            System.out.println("❌ Insufficient Balance!");
            return;
        }
        acc.setBalance(acc.getBalance() - amt);
        System.out.println("Withdrawal Successful!");
    }
}
