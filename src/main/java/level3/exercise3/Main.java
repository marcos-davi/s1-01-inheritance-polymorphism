package level3.exercise3;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LogisticsManager manager = new LogisticsManager();

    public static void main(String[] args) {
        int option;
        boolean exit = false;

        do {
            showMenu();
            option = readInt("Choose an option: ");

            switch (option) {
                case 1 -> {
                    addDriver();
                }
                case 2 -> {
                    removeDriver();

                }
                case 3 -> {
                    assignShipmentToDriver();

                }
                case 4 -> {
                    removeShipmentFromDriver();

                }
                case 5 -> {
                    showAllShipmentsByDriver();
                }
                case 6 -> {
                    System.out.println("Main.main6");
                }
                case 7 -> {
                    System.out.println("Main.main7");
                }
                case 0 -> {
                    exit = true;
                }
                default -> System.out.println("Invalid option. Please choose between 0 and 7.");
            }
        } while (!exit);
        scanner.close();
    }



    private static void addDriver() {
        String name = readRequiredInput("Enter the driver's name: ", "Name");
        if (name == null) return;

        String licenceId = readLicenseId();
        if (licenceId == null) return;

        if (manager.addDriver(name, licenceId)) {
            System.out.println("Driver added successfully");
        } else {
            System.out.println("Error: A driver with that licenseId already exists.");
        }
    }

    private static void removeDriver() {
        String licenceId = readLicenseId();
        if (licenceId == null) return;

        if (manager.removeDriver(licenceId)) {
            System.out.println("Driver removed successfully");
        } else {
            System.out.println("Error: A driver with that licenseId doesn't exist.");
        }
    }

    private static void assignShipmentToDriver() {
    }

    private static void removeShipmentFromDriver() {
        String licenceId = readLicenseId();
        if (licenceId == null) return;

        String trackingCode = readTrackingCode();
        if (trackingCode == null) return;
        if (manager.removeShipmentFromDriver(licenceId, trackingCode)) {
            System.out.println("Shipment removed successfully");
        } else {
            System.out.println("Error: Driver not found or shipment not assigned to this driver.");
        }
    }

    private static void showAllShipmentsByDriver() {
        String licenceId = readLicenseId();
        if (licenceId == null) return;

        if (!manager.hasDriver(licenceId)) {
            System.out.println("Error: Driver not found.");
            return;
        }

        List<Shipment> shipments = manager.getShipmentsByDriver(licenceId);
        if (shipments.isEmpty()) {
            System.out.println("This driver has no assigned shipments.");
            return;
        }
        for (Shipment shipment : shipments) {
            System.out.println("Tracking code: " + shipment.getTrackingCode());
            System.out.println("Destination: " + shipment.getDestination());
            System.out.println("Shipping cost: " + shipment.getShippingCost());
            System.out.println("Estimated days: " + shipment.getEstimatedDays());
        }
    }

    private static void showMenu() {
        System.out.println("1. Add Driver");
        System.out.println("2. Remove Driver");
        System.out.println("3. Assign Shipment");
        System.out.println("4. Remove Shipment");
        System.out.println("5. Show Driver Shipments");
        System.out.println("6. Calculate Shipment Cost");
        System.out.println("7. Calculate Shipment Days");
        System.out.println("0. Exit");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = Main.scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer number.");
            }
        }
    }

    private static String readRequiredInput(String prompt, String fieldName) {
        System.out.println(prompt);
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            System.out.println("Error: " + fieldName + " cannot be empty.");
            return null;
        }
        return value;
    }

    private static String readLicenseId() {
        return readRequiredInput("Enter the license ID: ", "License ID");
    }

    private static String readTrackingCode() {
        return readRequiredInput("Enter the tracking code: ", "Tracking code");
    }

    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.println(prompt + " (yes/no): ");
            String input = scanner.nextLine().trim();
            if ("yes".equalsIgnoreCase(input) || "y".equalsIgnoreCase(input)) return true;
            if ("no".equalsIgnoreCase(input) || "n".equalsIgnoreCase(input)) return false;
            System.out.println("Invalid input. Please enter 'yes' or 'no'.");
        }
    }
}
