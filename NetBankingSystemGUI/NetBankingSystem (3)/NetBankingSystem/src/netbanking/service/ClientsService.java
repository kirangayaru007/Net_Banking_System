package netbanking.service;

import netbanking.model.Clients;
import netbanking.repository.ClientsRepository;

public class ClientsService {

    public static Clients login(String mobile, String mpin) {

        // This method already checks both mobile + mpin
        Clients user = ClientsRepository.findClient(mobile, mpin);

        return user; // returns null if not found
    }
}
