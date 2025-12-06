package netbanking.util;

public class InputValidator {

    // ✔ Validate Mobile Number
    public static boolean isValidMobile(String mobile) {
        return mobile.matches("[6-9][0-9]{9}");
    }

    // ✔ Validate Name
    public static boolean isValidName(String name) {
        return name.matches("[A-Za-z ]{3,25}");
    }

    // ✔ Validate MPIN (4 digits only)
    public static boolean isValidMPIN(String mpin) {
        return mpin.matches("[0-9]{4}");
    }

    // ✔ Validate Account Number (6–12 digits)
    public static boolean isValidAccountNumber(String acc) {
        return acc.matches("[0-9]{6,12}");
    }
}
