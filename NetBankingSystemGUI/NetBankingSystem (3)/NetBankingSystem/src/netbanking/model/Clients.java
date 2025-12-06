package netbanking.model;

import java.util.ArrayList;
import java.util.List;

public class Clients {
    private String mobile;
    private String name;
    private String mpin; // secured later with encryption
    private List<BankAccount> accounts = new ArrayList<>();

    public Clients(String mobile, String name, String mpin) {
        this.mobile = mobile;
        this.name = name;
        this.mpin = mpin;
    }

    public String getMobileNumber() {
        return mobile;
    }

    public String getName() {
        return name;
    }

    public String getMpin() {
        return mpin;
    }

    public void setAccounts(List<BankAccount> accounts) {
        this.accounts = accounts;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public void setMpin(String mpin) {
        this.mpin = mpin;
    }

}
