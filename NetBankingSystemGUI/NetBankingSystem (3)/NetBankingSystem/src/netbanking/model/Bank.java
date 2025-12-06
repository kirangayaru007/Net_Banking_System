package netbanking.model;

public class Bank {
    private String bankName;
    private double transactionLimit;
    private double taxRate;

    public Bank(String bankName, double transactionLimit, double taxRate) {
        this.bankName = bankName;
        this.transactionLimit = transactionLimit;
        this.taxRate = taxRate;
    }

    public String getBankName() {
        return bankName;
    }

    public double getTransactionLimit() {
        return transactionLimit;
    }

    public double getTaxRate() {
        return taxRate;
    }
}
