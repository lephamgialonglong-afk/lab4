package LAB4;

import java.util.Scanner;

/**
 * @description:  BankTester.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      28 thg 9, 2025 17:23:57
 */

/**
 * BankTester.java
 * Menu-driven console application to manage bank accounts.
 */

public class BankTester {
    private static Bank bank;

    public static void main(String[] args) {
        bank = new Bank("MyBank", 50);
        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            try {
                switch (opt) {
                    case "1":
                        openAccount(sc);
                        break;
                    case "2":
                        deposit(sc);
                        break;
                    case "3":
                        withdraw(sc);
                        break;
                    case "4":
                        transfer(sc);
                        break;
                    case "5":
                        printAccounts();
                        break;
                    case "6":
                        System.out.println("Goodbye!"); sc.close(); return;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Bank Menu ===");
        System.out.println("1. Open account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Print accounts");
        System.out.println("6. Exit");
    }

    private static void openAccount(Scanner sc) {
        System.out.print("Account number: "); String acc = sc.nextLine().trim();
        System.out.print("Owner name: "); String owner = sc.nextLine().trim();
        System.out.print("Initial balance: "); double bal = Double.parseDouble(sc.nextLine().trim());
        bank.addNew(acc, owner, bal);
        System.out.println("Account created.");
    }

    private static void deposit(Scanner sc) {
        System.out.print("Account number: "); String acc = sc.nextLine().trim();
        BankAccount a = bank.find(acc);
        if (a == null) { System.out.println("Account not found."); return; }
        System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
        a.deposit(amt);
        System.out.println("Deposit successful. New balance: " + a.getBalance());
    }

    private static void withdraw(Scanner sc) {
        System.out.print("Account number: "); String acc = sc.nextLine().trim();
        BankAccount a = bank.find(acc);
        if (a == null) { System.out.println("Account not found."); return; }
        System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
        a.withdraw(amt);
        System.out.println("Withdraw successful. New balance: " + a.getBalance());
    }

    private static void transfer(Scanner sc) {
        System.out.print("Source account number: "); String src = sc.nextLine().trim();
        System.out.print("Target account number: "); String tgt = sc.nextLine().trim();
        BankAccount a = bank.find(src);
        BankAccount b = bank.find(tgt);
        if (a == null || b == null) { System.out.println("Source or target account not found."); return; }
        System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
        a.transfer(b, amt);
        System.out.println("Transfer successful. Source balance: " + a.getBalance());
    }

    private static void printAccounts() {
        BankAccount[] arr = bank.getAccounts();
        if (arr.length == 0) {
            System.out.println("No accounts."); return;
        }
        for (BankAccount a : arr) {
            System.out.println(a);
        }
        System.out.println("Total balance: " + bank.getTotalBalance());
    }
}


