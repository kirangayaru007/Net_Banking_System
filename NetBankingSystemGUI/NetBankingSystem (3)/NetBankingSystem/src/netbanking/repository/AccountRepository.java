package netbanking.repository;

import java.util.ArrayList;
import java.util.List;

import netbanking.model.BankAccount;

public class AccountRepository {

    private static List<BankAccount> accountList = new ArrayList<>();

    public static void addAccount(BankAccount account) {
        accountList.add(account);
    }

    public static BankAccount findAccount(String mobile, String accNum) {
        for (BankAccount acc : accountList) {
            if (acc.getMobileNumber().equals(mobile) &&
                    acc.getAccountNumber().equals(accNum)) {
                return acc;
            }
        }
        return null;
    }

    // 🔥 IMPORTANT for money transfer
    public static BankAccount findAccountByAccNum(String accNum) {
        for (BankAccount acc : accountList) {
            if (acc.getAccountNumber().equals(accNum)) {
                return acc;
            }
        }
        return null;
    }

    public static List<BankAccount> getAllAccounts() {
        return accountList;
    }

    public static boolean deleteAccount(String accountNum) {
        return accountList.removeIf(acc -> acc.getAccountNumber().equals(accountNum));
    }

}
