package netbanking.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import netbanking.model.Clients;

public class ClientsRepository {

    private static List<Clients> clientList = new ArrayList<>();

    static {
        clientList.add(new Clients("9876543210", "Kiran", "1234"));
        clientList.add(new Clients("9999999999", "Ravi", "1111"));
    }

    public static void addClient(Clients client) {
        clientList.add(client);
        saveClients(); // if saving to file
    }

    public static Clients findClient(String mobile, String mpin) {
        for (Clients c : clientList) {
            if (c.getMobileNumber().equals(mobile) && c.getMpin().equals(mpin)) {
                return c;
            }
        }
        return null;
    }

    public static List<Clients> getAllClients() {
        return clientList;
    }

    public static void saveClients() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("clients.txt"))) {
            for (Clients c : clientList) {
                bw.write(c.getMobileNumber() + "," + c.getName() + "," + c.getMpin());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean mobileExists(String mobile) {
        for (Clients c : clientList) {
            if (c.getMobileNumber().equals(mobile)) {
                return true;
            }
        }
        return false;
    }

    public static void loadClients() {
        try (BufferedReader br = new BufferedReader(new FileReader("clients.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.split(",");
                String mobile = arr[0];
                String name = arr[1];
                String mpin = arr[2];

                clientList.add(new Clients(name, mobile, mpin));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // saveClients() and loadClients() below if present
}
