import java.util.Scanner;

public class Authentication {

    private String callSign;
    private String location;

    public boolean authenticate() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Scan QR Code (format callSign:location)");

        String input = scanner.nextLine();

        // check format
        if (!input.contains(":")) {
            System.out.println("Invalid format. Use callSign:location");
            return false;
        }

        String[] parts = input.split(":");

        if (parts.length != 2) {
            System.out.println("Invalid QR structure.");
            return false;
        }

        callSign = parts[0];
        location = parts[1].toUpperCase();

        // check location
        if (!(location.equals("A") || location.equals("B") || location.equals("C"))) {
            System.out.println("Invalid location. Must be A, B, or C.");
            return false;
        }

        System.out.println("Authentication successful!");
        System.out.println("User: " + callSign + " at location " + location);

        return true;
    }

    public String getCallSign() {
        return callSign;
    }

    public String getLocation() {
        return location;
    }
}