package netbanking.service;

import java.util.Scanner;

import netbanking.model.Clients;
import netbanking.repository.ClientsRepository;
import netbanking.util.InputValidator;
import netbanking.util.OTPService;

public class AuthenticationService {

    private static Scanner sc = new Scanner(System.in);

    // ============================
    // LOGIN METHOD
    // ============================
    public static Clients login(String mobile, String mpin) {
        Clients user = ClientsRepository.findClient(mobile, mpin);

        if (user == null) {
            System.out.println("❌ Invalid credentials!");
            return null;
        }

        // OTP Authentication
        String otp = OTPService.generateOTP();
        System.out.println("🔐 OTP for Login: " + otp);

        System.out.print("Enter OTP: ");
        String entered = sc.nextLine();

        if (!entered.equals(otp)) {
            System.out.println("❌ Incorrect OTP! Login failed.");
            return null;
        }

        System.out.println("✔ Login Successful!");
        return user;
    }

    // ============================
    // CHANGE MPIN METHOD
    // ============================
    public static String changeMPIN(Clients user, String oldMPIN, String newMPIN, String confirmMPIN) {

        if (!user.getMpin().equals(oldMPIN)) {
            return "Old MPIN is incorrect!";
        }

        if (!newMPIN.equals(confirmMPIN)) {
            return "New MPIN and Confirm MPIN do not match!";
        }

        if (!InputValidator.isValidMPIN(newMPIN)) {
            return "MPIN must be exactly 4 digits!";
        }

        user.setMpin(newMPIN); // update MPIN

        return "OK";
    }

}
