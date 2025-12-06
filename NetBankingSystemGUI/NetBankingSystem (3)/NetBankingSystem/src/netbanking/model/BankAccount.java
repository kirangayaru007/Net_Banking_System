package netbanking.model;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String mobile;
    private String bankName;
    private String accountNumber;
    private double balance;

    private List<String> history = new ArrayList<>(); // 🔥 <- NEW

    public BankAccount(String mobile, String bankName, String accountNumber, double balance) {
        this.mobile = mobile;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getMobileNumber() {
        return mobile;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<String> getHistory() {
        return history;
    } // 🔥 <- NEW

    public void addHistory(String log) {
        history.add(log);
    } // 🔥 <- NEW
}
