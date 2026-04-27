package app;

import java.util.regex.*;

public class Main {

    // 🔹 Validate Train ID
    public static boolean isValidTrainID(String trainId) {
        String regex = "TRN-\\d{4}";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(trainId);
        return matcher.matches();
    }

    // 🔹 Validate Cargo Code
    public static boolean isValidCargoCode(String cargoCode) {
        String regex = "PET-[A-Z]{2}";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cargoCode);
        return matcher.matches();
    }

    // 🔹 Main Method
    public static void main(String[] args) {

        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";

        boolean trainValid = isValidTrainID(trainId);
        boolean cargoValid = isValidCargoCode(cargoCode);

        System.out.println("Train ID: " + trainId + " → " + (trainValid ? "Valid" : "Invalid"));
        System.out.println("Cargo Code: " + cargoCode + " → " + (cargoValid ? "Valid" : "Invalid"));
    }
}