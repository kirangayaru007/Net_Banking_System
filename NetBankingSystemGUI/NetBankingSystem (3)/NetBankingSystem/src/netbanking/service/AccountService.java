package netbanking.service;

import java.util.Scanner;
import netbanking.model.Clients;
import netbanking.model.BankAccount;
import netbanking.repository.AccountRepository;
import netbanking.util.InputValidator;

public class AccountService {

    private static Scanner sc = new Scanner(System.in);

    // ======================= CONSOLE VERSION ==========================
    public static void addBankAccount(Clients user) {
        System.out.println("\n--- Add Bank Account ---");

        System.out.print("Enter Bank Name: ");
        String bankName = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        // Validate account number
        while (!InputValidator.isValidAccountNumber(accNum)) {
            System.out.print("❌ Invalid Account Number! Enter 6–12 digits only: ");
            accNum = sc.nextLine();
        }

        // Duplicate check
        if (AccountRepository.findAccount(user.getMobileNumber(), accNum) != null) {
            System.out.println("❌ Account already exists!");
            return;
        }

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        BankAccount account = new BankAccount(user.getMobileNumber(), bankName, accNum, balance);

        // Add to user's list
        user.addAccount(account);

        // Add to repository list
        AccountRepository.addAccount(account);

        System.out.println("✅ Bank Account Added Successfully!");
    }

    // ======================= GUI VERSION ==========================
    public static String addBankAccount(Clients user,
            String bankName,
            String accNum,
            double balance) {

        // Validate account number
        if (!InputValidator.isValidAccountNumber(accNum)) {
            return "Invalid Account Number! Enter 6–12 digits only.";
        }

        // Duplicate check
        if (AccountRepository.findAccount(user.getMobileNumber(), accNum) != null) {
            return "Account already exists!";
        }

        // Create account
        BankAccount account = new BankAccount(
                user.getMobileNumber(),
                bankName,
                accNum,
                balance);

        // Add to user's list
        user.addAccount(account);

        // Add to repository
        AccountRepository.addAccount(account);

        return "OK";
    }

    // ======================= TRANSFER MONEY ==========================
    public static String transferMoney(Clients user,
            String fromAccNum,
            String toAccNum,
            double amount) {

        if (fromAccNum.equals(toAccNum)) {
            return "Cannot transfer to the same account!";
        }

        BankAccount from = AccountRepository.findAccount(user.getMobileNumber(), fromAccNum);
        if (from == null) {
            return "Source account not found!";
        }

        BankAccount to = AccountRepository.findAccountByAccNum(toAccNum);
        if (to == null) {
            return "Target account does not exist!";
        }

        if (from.getBalance() < amount) {
            return "Insufficient balance!";
        }

        // Perform transfer
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        // Add history log
        from.addHistory("DEBIT -> Sent ₹" + amount + " to " + toAccNum);
        to.addHistory("CREDIT -> Received ₹" + amount + " from " + fromAccNum);

        return "OK";
    }

    public static String depositMoney(Clients user,
            String accountNum,
            double amount) {

        BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(), accountNum);

        if (acc == null) {
            return "Account not found!";
        }

        if (amount <= 0) {
            return "Invalid amount!";
        }

        acc.setBalance(acc.getBalance() + amount);
        acc.addHistory("CREDIT -> Deposited ₹" + amount);

        return "OK";
    }

    public static String withdrawMoney(Clients user,
            String accountNum,
            double amount) {

        BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(), accountNum);

        if (acc == null) {
            return "Account not found!";
        }

        if (amount <= 0) {
            return "Invalid amount!";
        }

        if (acc.getBalance() < amount) {
            return "Insufficient balance!";
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.addHistory("DEBIT -> Withdrawn ₹" + amount);

        return "OK";
    }

    // ======================= CONSOLE VIEW ==========================
    public static void viewAccounts(Clients user) {
        System.out.println("\n--- Your Bank Accounts ---");
        if (user.getAccounts().isEmpty()) {
            System.out.println("⚠ No accounts linked!");
            return;
        }
        for (BankAccount acc : user.getAccounts()) {
            System.out.println(
                    acc.getBankName() + "  |  " +
                            acc.getAccountNumber() + "  |  Balance: " + acc.getBalance());
        }
    }

    public static String deleteBankAccount(Clients user, String accNum) {

        BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(), accNum);

        if (acc == null) {
            return "Account not found!";
        }

        // Remove from user's list
        user.getAccounts().remove(acc);

        // Remove from repository
        AccountRepository.deleteAccount(accNum);

        return "OK";
    }

}
