package JAVA_PE1;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static SubscriptionManager manager = new SubscriptionManager();

    public static void main(String[] args) {
        if (!manager.hasData()) {
            manager.loadSampleData();
        }
        
        int choice = -1;

        while (choice != 0) {
            showMenu();
            choice = readInt("Enter choice: ");

            if (choice == 1) {
                registerSubscription();
            } else if (choice == 2) {
                int days = readInt("Show subscriptions expiring within how many days? ");
                manager.showExpiringWithin(days);
            } else if (choice == 3) {
                int id = readInt("Enter subscription ID: ");
                System.out.println(manager.recordRenewal(id));
            } else if (choice == 4) {
                int id = readInt("Enter subscription ID: ");
                System.out.println(manager.cancelSubscription(id));
            } else if (choice == 5) {
                int id = readInt("Enter subscription ID: ");
                double charge = readDouble("Enter new charge: ");
                System.out.println(manager.changeCost(id, charge));
            } else if (choice == 6) {
                manager.showMonthlyExpenseReport();
            } else if (choice == 7) {
                manager.showRenewalSchedule();
            } else if (choice == 8) {
                manager.showActiveSubscriptions();
            } else if (choice == 9) {
                manager.showHistory();
            } else if (choice == 10) {
                manager.showAllSubscriptions();
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("===== Subscription Renewal Alert Center =====");
        System.out.println("1. Register subscription");
        System.out.println("2. Show subscriptions expiring within N days");
        System.out.println("3. Record renewal");
        System.out.println("4. Cancel subscription");
        System.out.println("5. Change cost");
        System.out.println("6. Report: Monthly recurring expenses");
        System.out.println("7. Report: Renewal schedule");
        System.out.println("8. Report: Active subscriptions");
        System.out.println("9. View history log");
        System.out.println("10. View all subscriptions");
        System.out.println("0. Exit");
    }

    private static void registerSubscription() {
        System.out.print("Service name: ");
        String name = scanner.nextLine();

        System.out.print("Plan type (e.g. Basic, Premium): ");
        String plan = scanner.nextLine();

        String frequency = "";
        while (!manager.isValidFrequency(frequency)) {
            System.out.print("Frequency (MONTHLY / QUARTERLY / YEARLY): ");
            frequency = scanner.nextLine().trim().toUpperCase();
        }

        double charge = readDouble("Charge: ");

        LocalDate activationDate = readDate("Activation date (yyyy-mm-dd, press Enter for today): ");

        String preference = "";
        while (!manager.isValidPreference(preference)) {
            System.out.print("Renewal preference (AUTO / MANUAL): ");
            preference = scanner.nextLine().trim().toUpperCase();
        }

        Subscription s = manager.addSubscription(name, plan, frequency, charge, activationDate, preference);
        System.out.println("Registered successfully:");
        s.display();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static LocalDate readDate(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine().trim();
            if (text.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(text);
            } catch (Exception e) {
                System.out.println("Invalid date. Use yyyy-mm-dd.");
            }
        }
    }
}