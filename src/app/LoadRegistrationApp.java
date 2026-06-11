
package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LoadRegistrationApp {
    static Scanner scanner = new Scanner(System.in);

    static double loadBalance = 500.00;
    static int smartPoints = 0;

    static String activePromo = "None";
    static int promoDays = 0;

    static String transactionHistory = "";

    public static void main(String[] args) {

        validateUssdCode();

        while (true) {
            try {
                mainMenu();
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid Input! Numbers only.");
                scanner.nextLine();
                pause();
            }
        }
    }

    // USSD VALIDATION
    public static void validateUssdCode() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("    Welcome to SMART Services");
        System.out.println("=================================");
        System.out.println("Dial *123# to access SMART Services");
        System.out.print("Enter USSD Code: ");
        String ussd = scanner.nextLine();

        if (!ussd.equals("*123#")) {
            System.out.println("\nInvalid USSD Code!");
            System.exit(0);
        }

        System.out.println("\nWelcome to SMART!");
        pause();
    }

    // MAIN MENU
    public static void mainMenu() {

        clearScreen();

        System.out.println("=================================");
        System.out.println("           SMART MENU");
        System.out.println("=================================");
        System.out.printf("Balance : P%.2f%n", loadBalance);
        System.out.println("Points  : " + smartPoints);
        System.out.println("---------------------------------");
        System.out.println("[1] All Text Promos");
        System.out.println("[2] All Call Promos");
        System.out.println("[3] Data Promos");
        System.out.println("[4] All-In Promos");
        System.out.println("[5] Giga Video");
        System.out.println("[6] Reload Balance");
        System.out.println("[7] Transaction History");
        System.out.println("[8] Smart Rewards");
        System.out.println("[9] Active Promo");
        System.out.println("[10] Check Balance");
        System.out.println("[11] Exit");
        System.out.println("---------------------------------");
        System.out.print("Enter Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                allTextPromo();
                break;

            case 2:
                allCallPromo();
                break;

            case 3:
                dataPromo();
                break;

            case 4:
                allInPromo();
                break;

            case 5:
                gigaVideoPromo();
                break;

            case 6:
                reloadBalance();
                break;

            case 7:
                transactionHistory();
                break;

            case 8:
                showSmartPoints();
                break;

            case 9:
                showActivePromo();
                break;

            case 10:
                checkBalance();
                break;

            case 11:
                exitConfirmation();
                break;

            default:
                System.out.println("\nInvalid Choice!");
                pause();
        }
    }

    // ALL TEXT PROMOS
    public static void allTextPromo() {

        clearScreen();

        System.out.println("===== ALL TEXT PROMOS =====");
        System.out.println("[1] TEXT20 - 2 Days - P20");
        System.out.println("[2] TEXT50 - 7 Days - P50");
        System.out.println("[3] Back");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("TEXT20", 2, 20);
                break;

            case 2:
                subscribe("TEXT50", 7, 50);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    // ALL CALL PROMOS
    public static void allCallPromo() {

        clearScreen();

        System.out.println("===== ALL CALL PROMOS =====");
        System.out.println("[1] CALL30 - 1 Day - P30");
        System.out.println("[2] CALL99 - 7 Days - P99");
        System.out.println("[3] Back");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("CALL30", 1, 30);
                break;

            case 2:
                subscribe("CALL99", 7, 99);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    // DATA PROMOS
    public static void dataPromo() {

        clearScreen();

        System.out.println("===== DATA PROMOS =====");
        System.out.println("[1] 2GB DATA - 3 Days - P50");
        System.out.println("[2] 6GB DATA - 7 Days - P99");
        System.out.println("[3] 12GB DATA - 30 Days - P199");
        System.out.println("[4] Back");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("2GB DATA", 3, 50);
                break;

            case 2:
                subscribe("6GB DATA", 7, 99);
                break;

            case 3:
                subscribe("12GB DATA", 30, 199);
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    // ALL-IN PROMOS
    public static void allInPromo() {

        clearScreen();

        System.out.println("===== ALL-IN PROMOS =====");
        System.out.println("[1] ALL-IN 99 - 7 Days");
        System.out.println("[2] ALL-IN 149 - 15 Days");
        System.out.println("[3] Back");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("ALL-IN 99", 7, 99);
                break;

            case 2:
                subscribe("ALL-IN 149", 15, 149);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    // GIGA VIDEO
    public static void gigaVideoPromo() {

        clearScreen();

        System.out.println("===== GIGA VIDEO =====");
        System.out.println("[1] GIGA VIDEO 99 - 7 Days");
        System.out.println("[2] GIGA VIDEO 149 - 15 Days");
        System.out.println("[3] Back");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                subscribe("GIGA VIDEO 99", 7, 99);
                break;

            case 2:
                subscribe("GIGA VIDEO 149", 15, 149);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    // SUBSCRIBE
    public static void subscribe(String promo, int days, int price) {

        clearScreen();

        System.out.println("=================================");
        System.out.println("PROMO : " + promo);
        System.out.println("PRICE : P" + price);
        System.out.println("VALID : " + days + " Day(s)");
        System.out.println("=================================");
        System.out.println("[1] Subscribe");
        System.out.println("[2] Cancel");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();

        if (choice == 1) {

            if (loadBalance >= price) {

                loadBalance -= price;

                activePromo = promo;
                promoDays = days;

                int earnedPoints = price / 10;
                smartPoints += earnedPoints;

                transactionHistory += "\nSubscribed to "
                        + promo + " (P" + price + ")";

                clearScreen();

                System.out.println("========== RECEIPT ==========");
                System.out.println("Promo : " + promo);
                System.out.println("Price : P" + price);
                System.out.println("Days  : " + days);
                System.out.println("Points Earned : " + earnedPoints);
                System.out.printf("Remaining Balance : P%.2f%n", loadBalance);
                System.out.println("=============================");

            } else {
                System.out.println("\nInsufficient Balance!");
            }

        } else {
            System.out.println("\nSubscription Cancelled.");
        }

        pause();
    }

    // RELOAD
    public static void reloadBalance() {

        clearScreen();

        System.out.print("Enter Reload Amount: P");
        double amount = scanner.nextDouble();

        if (amount > 0) {

            loadBalance += amount;

            transactionHistory += "\nReloaded P" + amount;

            System.out.println("\nReload Successful!");
            System.out.printf("New Balance: P%.2f%n", loadBalance);

        } else {
            System.out.println("Invalid Amount!");
        }

        pause();
    }

    // TRANSACTION HISTORY
    public static void transactionHistory() {

        clearScreen();

        System.out.println("===== TRANSACTION HISTORY =====");

        if (transactionHistory.isEmpty()) {
            System.out.println("No Transactions Yet.");
        } else {
            System.out.println(transactionHistory);
        }

        pause();
    }

    // REWARDS
    public static void showSmartPoints() {

        clearScreen();

        System.out.println("===== SMART REWARDS =====");
        System.out.println("Current Points: " + smartPoints);

        pause();
    }

    // ACTIVE PROMO
    public static void showActivePromo() {

        clearScreen();

        System.out.println("===== ACTIVE PROMO =====");
        System.out.println("Promo : " + activePromo);
        System.out.println("Remaining Days : " + promoDays);

        pause();
    }

    // BALANCE
    public static void checkBalance() {

        clearScreen();

        System.out.println("===== BALANCE INQUIRY =====");
        System.out.printf("Current Balance : P%.2f%n", loadBalance);

        pause();
    }

    // EXIT
    public static void exitConfirmation() {

        scanner.nextLine();

        System.out.print("\nAre you sure you want to exit? (Y/N): ");
        char choice = scanner.nextLine().charAt(0);

        if (choice == 'Y' || choice == 'y') {
            System.out.println("\nThank you for using SMART Services!");
            System.exit(0);
        }
    }

    // PAUSE
    public static void pause() {

        System.out.print("\nPress ENTER to continue...");
        scanner.nextLine();
        scanner.nextLine();
    }

    // CLEAR SCREEN
    public static void clearScreen() {

        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }
}