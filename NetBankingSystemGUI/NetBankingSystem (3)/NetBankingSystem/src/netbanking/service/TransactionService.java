/*
 * package netbanking.service;
 * 
 * import java.time.LocalDate;
 * import java.util.List;
 * import java.util.Scanner;
 * import netbanking.model.BankAccount;
 * import netbanking.model.Clients;
 * import netbanking.model.Transaction;
 * import netbanking.repository.AccountRepository;
 * import netbanking.repository.TransactionRepository;
 * 
 * public class TransactionService {
 * 
 * private static Scanner sc = new Scanner(System.in);
 * 
 * public static void deposit(Clients user) {
 * System.out.print("Enter Account Number: ");
 * String accNum = sc.nextLine();
 * System.out.print("Enter Amount: ");
 * double amount = sc.nextDouble();
 * sc.nextLine();
 * 
 * BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(),
 * accNum);
 * 
 * if (acc != null) {
 * acc.setBalance(acc.getBalance() + amount);
 * AccountRepository.saveAccounts();
 * 
 * TransactionRepository.recordTransaction(
 * new Transaction(user.getMobileNumber(), accNum, amount, 0,
 * LocalDate.now().toString()));
 * 
 * System.out.println("✔ Amount Deposited Successfully!");
 * } else {
 * System.out.println("❌ Account Not Found!");
 * }
 * }
 * 
 * public static void withdraw(Clients user) {
 * System.out.print("Enter Account Number: ");
 * String accNum = sc.nextLine();
 * System.out.print("Enter Amount: ");
 * double amount = sc.nextDouble();
 * sc.nextLine();
 * 
 * BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(),
 * accNum);
 * 
 * if (acc != null) {
 * if (acc.getBalance() >= amount) {
 * acc.setBalance(acc.getBalance() - amount);
 * AccountRepository.saveAccounts();
 * 
 * TransactionRepository.recordTransaction(
 * new Transaction(accNum, user.getMobileNumber(), amount, 0,
 * LocalDate.now().toString()));
 * 
 * System.out.println("✔ Withdrawal Successful!");
 * } else {
 * System.out.println("❌ Insufficient Balance!");
 * }
 * } else {
 * System.out.println("❌ Account Not Found!");
 * }
 * }
 * 
 * public static void transfer(Clients user) {
 * System.out.print("Enter From Account Number: ");
 * String fromAccNum = sc.nextLine();
 * System.out.print("Enter To Account Number: ");
 * String toAccNum = sc.nextLine();
 * System.out.print("Enter Amount: ");
 * double amount = sc.nextDouble();
 * sc.nextLine();
 * 
 * BankAccount fromAcc = AccountRepository.findAccount(user.getMobileNumber(),
 * fromAccNum);
 * BankAccount toAcc = AccountRepository.findAccount(user.getMobileNumber(),
 * toAccNum);
 * 
 * if (fromAcc != null && toAcc != null) {
 * if (fromAcc.getBalance() >= amount) {
 * fromAcc.setBalance(fromAcc.getBalance() - amount);
 * toAcc.setBalance(toAcc.getBalance() + amount);
 * AccountRepository.saveAccounts();
 * 
 * TransactionRepository.recordTransaction(
 * new Transaction(fromAccNum, toAccNum, amount, 0,
 * LocalDate.now().toString()));
 * 
 * System.out.println("✔ Transfer Successful!");
 * } else {
 * System.out.println("❌ Insufficient Balance!");
 * }
 * } else {
 * System.out.println("❌ Source or Destination Account Invalid!");
 * }
 * }
 * 
 * public static void checkBalance(Clients user) {
 * System.out.print("Enter Account Number: ");
 * String accNum = sc.nextLine();
 * 
 * BankAccount acc = AccountRepository.findAccount(user.getMobileNumber(),
 * accNum);
 * 
 * if (acc != null) {
 * System.out.println("💰 Current Balance: ₹" + acc.getBalance());
 * } else {
 * System.out.println("❌ Account Not Found!");
 * }
 * }
 * 
 * public static void viewTransactions(Clients user) {
 * List<Transaction> list =
 * TransactionRepository.getTransactionsByMobile(user.getMobileNumber());
 * 
 * if (list.isEmpty()) {
 * System.out.println("📭 No transactions found.");
 * return;
 * }
 * 
 * System.out.println("\n===== TRANSACTION HISTORY =====");
 * for (Transaction t : list) {
 * System.out.println(
 * t.getDate() + " | From: " + t.getSenderMobile() +
 * " | To: " + t.getReceiverMobile() +
 * " | Amount: ₹" + t.getAmount() +
 * " | Tax: ₹" + t.getTax());
 * }
 * }
 * }
 */