package netbanking.repository;

import netbanking.model.Transaction;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    private static final String FILE = "transactions.txt";
    private static List<Transaction> transactionList = new ArrayList<>();

    // Load transactions on startup
    static {
        loadTransactions();
    }

    public static void recordTransaction(Transaction t) {
        transactionList.add(t);
        saveTransactions();
    }

    public static List<Transaction> getTransactionsByMobile(String mobile) {
        List<Transaction> list = new ArrayList<>();
        for (Transaction t : transactionList) {
            if (t.getSenderMobile().equals(mobile) || t.getReceiverMobile().equals(mobile)) {
                list.add(t);
            }
        }
        return list;
    }

    private static void saveTransactions() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Transaction t : transactionList) {
                bw.write(t.getSenderMobile() + "," + t.getReceiverMobile() + "," +
                        t.getAmount() + "," + t.getTax() + "," + t.getDate());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void loadTransactions() {
        File file = new File(FILE);
        if (!file.exists())
            return;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                transactionList.add(
                        new Transaction(p[0], p[1], Double.parseDouble(p[2]),
                                Double.parseDouble(p[3]), p[4]));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
