
package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LoadRegistrationApp_V3 {
    
    static Scanner scanner = new Scanner(System.in);
    static double balance = 100.00;

    public static void main(String[] args) {

        validateUSSD();

        while (true) {
            try {
                mainMenu();
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid input! Numbers only.");
                scanner.nextLine();
                pause();
            }
        }
    }

    public static void validateUSSD() {

        clearScreen();
        System.out.println("=================================");
        System.out.println("      WELCOME TO DITO");
        System.out.println("=================================");
        System.out.print("Dial USSD Code: ");

        String ussd = scanner.nextLine();

        if (!ussd.equals("*185#")) {
            System.out.println("\nInvalid USSD Code.");
            System.out.println("Session Ended.");
            System.exit(0);
        }

        System.out.println("\nConnecting...");
        pause();
    }

    public static void mainMenu() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("         DITO SERVICES");
        System.out.println("=================================");
        System.out.printf("Balance: ₱%.2f%n", balance);

        System.out.println("\n[1] Data Promos");
        System.out.println("[2] Calls & Text");
        System.out.println("[3] Combo Promos");
        System.out.println("[4] Check Balance");
        System.out.println("[5] Exit");

        System.out.print("\nEnter Choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                dataPromos();
                break;
            case 2:
                callsAndText();
                break;
            case 3:
                comboPromos();
                break;
            case 4:
                checkBalance();
                break;
            case 5:
                exitProgram();
                break;
            default:
                System.out.println("\nInvalid Choice!");
                pause();
        }
    }

    public static void dataPromos() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("          DATA PROMOS");
        System.out.println("=================================");
        System.out.println("[1] 2GB  - ₱20 (1 Day)");
        System.out.println("[2] 5GB  - ₱50 (3 Days)");
        System.out.println("[3] 10GB - ₱99 (7 Days)");
        System.out.println("[4] Back");

        System.out.print("\nEnter Choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("2GB Data", 20, 1);
                break;
            case 2:
                subscribe("5GB Data", 50, 3);
                break;
            case 3:
                subscribe("10GB Data", 99, 7);
                break;
            case 4:
                return;
            default:
                System.out.println("\nInvalid Choice!");
                pause();
        }
    }

    public static void callsAndText() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("        CALLS & TEXT");
        System.out.println("=================================");
        System.out.println("[1] Unli Text - ₱10 (1 Day)");
        System.out.println("[2] Unli Calls - ₱20 (1 Day)");
        System.out.println("[3] Unli Calls & Text - ₱50 (3 Days)");
        System.out.println("[4] Back");

        System.out.print("\nEnter Choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("Unli Text", 10, 1);
                break;
            case 2:
                subscribe("Unli Calls", 20, 1);
                break;
            case 3:
                subscribe("Unli Calls & Text", 50, 3);
                break;
            case 4:
                return;
            default:
                System.out.println("\nInvalid Choice!");
                pause();
        }
    }

    public static void comboPromos() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("         COMBO PROMOS");
        System.out.println("=================================");
        System.out.println("[1] Level-Up 99");
        System.out.println("    10GB + Unli Text");
        System.out.println();
        System.out.println("[2] Level-Up 199");
        System.out.println("    25GB + Calls & Text");
        System.out.println();
        System.out.println("[3] Back");

        System.out.print("\nEnter Choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("Level-Up 99", 99, 7);
                break;
            case 2:
                subscribe("Level-Up 199", 199, 30);
                break;
            case 3:
                return;
            default:
                System.out.println("\nInvalid Choice!");
                pause();
        }
    }

    public static void subscribe(String promo, double price, int days) {

        clearScreen();

        System.out.println("=================================");
        System.out.println("     CONFIRM SUBSCRIPTION");
        System.out.println("=================================");
        System.out.println("Promo    : " + promo);
        System.out.println("Validity : " + days + " Day(s)");
        System.out.println("Price    : ₱" + price);

        System.out.println("\n[1] Confirm");
        System.out.println("[2] Cancel");

        System.out.print("\nEnter Choice: ");
        int choice = scanner.nextInt();

        if (choice == 1) {

            if (balance >= price) {

                balance -= price;

                clearScreen();

                System.out.println("=================================");
                System.out.println("          SUCCESSFUL");
                System.out.println("=================================");
                System.out.println("Promo Registered!");
                System.out.println("Promo: " + promo);
                System.out.printf("Remaining Balance: ₱%.2f%n", balance);

            } else {

                clearScreen();

                System.out.println("=================================");
                System.out.println("      INSUFFICIENT BALANCE");
                System.out.println("=================================");
                System.out.printf("Current Balance: ₱%.2f%n", balance);
                System.out.println("Required Amount: ₱" + price);
            }

            pause();

        } else if (choice == 2) {
            return;
        } else {
            System.out.println("\nInvalid Choice!");
            pause();
        }
    }

    public static void checkBalance() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("         MY BALANCE");
        System.out.println("=================================");
        System.out.printf("Available Load: ₱%.2f%n", balance);

        pause();
    }

    public static void exitProgram() {

        scanner.nextLine();

        clearScreen();

        System.out.print("Are you sure you want to exit? (Y/N): ");
        char choice = scanner.nextLine().toUpperCase().charAt(0);

        if (choice == 'Y') {
            System.out.println("\nThank you for using DITO Services.");
            System.exit(0);
        }
    }

    public static void pause() {

        System.out.println("\nPress Enter to continue...");

        try {
            System.in.read();
        } catch (Exception e) {
        }
    }

    public static void clearScreen() {

        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}
