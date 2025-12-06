package netbanking.model;

public class Transaction {
    private String senderMobile;
    private String receiverMobile;
    private double amount;
    private double tax;
    private String date;

    public Transaction(String senderMobile, String receiverMobile, double amount, double tax, String date) {
        this.senderMobile = senderMobile;
        this.receiverMobile = receiverMobile;
        this.amount = amount;
        this.tax = tax;
        this.date = date;
    }

    public String getSenderMobile() {
        return senderMobile;
    }

    public String getReceiverMobile() {
        return receiverMobile;
    }

    public double getAmount() {
        return amount;
    }

    public double getTax() {
        return tax;
    }

    public String getDate() {
        return date;
    }
}
