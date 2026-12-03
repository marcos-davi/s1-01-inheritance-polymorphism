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
            option = readInt(scanner, "Choose an option: ");

            switch (option) {
                case 1 -> {
                    addDriver(scanner, manager);
                }
                case 2 -> {
                    removeShipmentFromDriver(scanner, manager);

                }
                case 3 -> {
                    getShipmentsByDriver(scanner);
                }
                case 4 -> {
                    System.out.println("Main.main4");
                }
                case 5 -> {
                    System.out.println("Main.main5");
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

    }

    private static void addDriver(Scanner scanner, LogisticsManager manager) {
        System.out.println("Enter the driver's name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: The name cannot be empty.");
            return;
        }
        System.out.println("Enter the licenceId: ");
        String licenseId = scanner.nextLine().trim();
        if (licenseId.isEmpty()) {
            System.out.println("Error: The licenceId cannot be empty.");
            return;
        }
        Driver driveAdd = new Driver(name, licenseId);
        if (manager.addDriver(driveAdd)) {
            System.out.println("Driver added successfully");
        } else {
            System.out.println("Error: A driver with that licenseId already exists.");
        }

    }

    public static void removeShipmentFromDriver(Scanner scanner, LogisticsManager manager) {
        System.out.println("Enter the licenceId: ");
        String licenseId = scanner.nextLine().trim();
        if (licenseId.isEmpty()) {
            System.out.println("Error: The license ID cannot be empty.");
            return;
        }
        System.out.println("Enter the tracking code: ");

        String trackingCode = scanner.nextLine().trim();
        if (trackingCode.isEmpty()) {
            System.out.println("Error: The tracking code cannot be empty.");
            return;
        }
        if (manager.removeShipmentFromDriver(licenseId, trackingCode)) {
            System.out.println("Shipment removed successfully");
        } else {
            System.out.println("Error: Driver not found or shipment not assigned to this driver.");
        }
    }

    private static void getShipmentsByDriver(Scanner scanner) {
        System.out.println("Enter the licenceId: ");
        String licenceId = scanner.nextLine().trim();

        if (licenceId.isEmpty()) {
            System.out.println("Error: The license ID cannot be empty.");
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

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer number.");
            }
        }
    }


}
