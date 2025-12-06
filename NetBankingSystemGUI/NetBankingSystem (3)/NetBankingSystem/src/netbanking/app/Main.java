package netbanking.app;

import java.util.Scanner;

import netbanking.model.Clients;
import netbanking.model.BankAccount;
import netbanking.repository.ClientsRepository;
import netbanking.repository.AccountRepository;
import netbanking.service.AuthenticationService;
import netbanking.service.AccountService;
import netbanking.util.InputValidator;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Clients loggedUser = null;

        while (true) {
            System.out.println("\n===== NET BANKING SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter option: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    loggedUser = loginUser();
                    if (loggedUser != null) {
                        loggedMenu(loggedUser);
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using NetBanking System!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid option!");
            }
        }
    }

    // ============================
    // REGISTER USER
    // ============================
    private static void registerUser() {

        System.out.println("\n--- Register ---");

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();
        while (!InputValidator.isValidMobile(mobile) || ClientsRepository.mobileExists(mobile)) {
            System.out.print("❌ Invalid or Existing Mobile! Enter again: ");
            mobile = sc.nextLine();
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        while (!InputValidator.isValidName(name)) {
            System.out.print("❌ Invalid Name! Enter again: ");
            name = sc.nextLine();
        }

        System.out.print("Set MPIN (4 digits): ");
        String mpin = sc.nextLine();
        while (!InputValidator.isValidMPIN(mpin)) {
            System.out.print("❌ Invalid MPIN! Enter 4 digits: ");
            mpin = sc.nextLine();
        }

        Clients newUser = new Clients(mobile, name, mpin);
        ClientsRepository.addClient(newUser);

        System.out.println("✔ Registration Successful!");
    }

    // ============================
    // LOGIN USER
    // ============================
    private static Clients loginUser() {
        System.out.println("\n--- Login ---");

        System.out.print("Enter Mobile Number: ");
        String mob = sc.nextLine();

        System.out.print("Enter MPIN: ");
        String pin = sc.nextLine();

        return AuthenticationService.login(mob, pin);
    }

    private static void changeMPINConsole(Clients user) {

        System.out.print("Enter Old MPIN: ");
        String oldMPIN = sc.nextLine();

        System.out.print("Enter New MPIN: ");
        String newMPIN = sc.nextLine();

        System.out.print("Confirm New MPIN: ");
        String confirmMPIN = sc.nextLine();

        String result = AuthenticationService.changeMPIN(user, oldMPIN, newMPIN, confirmMPIN);

        if ("OK".equals(result)) {
            System.out.println("✔ MPIN changed successfully!");
        } else {
            System.out.println("❌ " + result);
        }
    }

    // ============================
    // USER MENU AFTER LOGIN
    // ============================
    private static void loggedMenu(Clients user) {

        while (true) {

            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Add Bank Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Check Balance");
            System.out.println("7. View Transaction History");
            System.out.println("8. Change MPIN");
            System.out.println("9. Logout");
            System.out.print("Enter option: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    AccountService.addBankAccount(user);
                    break;

                case 2:
                    AccountService.viewAccounts(user);
                    break;

                case 3:
                    depositConsole(user);
                    break;

                case 4:
                    withdrawConsole(user);
                    break;

                case 5:
                    transferConsole(user);
                    break;

                case 6:
                    checkBalanceConsole(user);
                    break;

                case 7:
                    viewHistoryConsole(user);
                    break;

                case 8:
                    changeMPINConsole(user);
                    break;

                case 9:
                    System.out.println("🚪 Logged out!");
                    return;

                default:
                    System.out.println("❌ Invalid option!");
            }
        }
    }

    // ============================
    // DEPOSIT (Console version)
    // ============================
    private static void depositConsole(Clients user) {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        String result = AccountService.depositMoney(user, accNum, amount);

        System.out.println(result.equals("OK") ? "✔ Deposit Successful!" : "❌ " + result);
    }

    // ============================
    // WITHDRAW (Console)
    // ============================
    private static void withdrawConsole(Clients user) {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        String result = AccountService.withdrawMoney(user, accNum, amount);

        System.out.println(result.equals("OK") ? "✔ Withdrawal Successful!" : "❌ " + result);
    }

    // ============================
    // TRANSFER (Console)
    // ============================
    private static void transferConsole(Clients user) {
        System.out.print("Enter From Account Number: ");
        String fromAcc = sc.nextLine();

        System.out.print("Enter To Account Number: ");
        String toAcc = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        String result = AccountService.transferMoney(user, fromAcc, toAcc, amount);

        System.out.println(result.equals("OK") ? "✔ Transfer Successful!" : "❌ " + result);
    }

    // ============================
    // BALANCE CHECK
    // ============================
    private static void checkBalanceConsole(Clients user) {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(), accNum);

        if (acc == null)
            System.out.println("❌ Account not found!");
        else
            System.out.println("💰 Current Balance: ₹" + acc.getBalance());
    }

    // ============================
    // VIEW TRANSACTION HISTORY
    // ============================
    private static void viewHistoryConsole(Clients user) {

        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(), accNum);

        if (acc == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (acc.getHistory().isEmpty()) {
            System.out.println("📭 No transactions yet.");
            return;
        }

        for (String log : acc.getHistory()) {
            System.out.println(log);
        }
    }
}
