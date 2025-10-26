package com.example.bank;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("== Bank Account Management ==");
        while (true) {
            try {
                System.out.println("\n1) Open  2) Deposit  3) Withdraw  4) Balance  5) List  0) Exit");
                System.out.print("Choose: ");
                int choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1 -> open();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> balance();
                    case 5 -> list();
                    case 0 -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void open() {
        System.out.print("New ID: "); String id = sc.nextLine().trim();
        System.out.print("Owner: "); String owner = sc.nextLine().trim();
        System.out.print("Initial balance: "); double bal = Double.parseDouble(sc.nextLine().trim());
        Account a = bank.open(id, owner, bal);
        System.out.println("Opened: " + a);
    }

    private static void deposit() {
        System.out.print("Account ID: "); String id = sc.nextLine().trim();
        System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
        bank.get(id).deposit(amt);
        System.out.printf("Deposited. New balance: %.2f%n", bank.get(id).getBalance());
    }

    private static void withdraw() {
        System.out.print("Account ID: "); String id = sc.nextLine().trim();
        System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
        bank.get(id).withdraw(amt);
        System.out.printf("Withdrawn. New balance: %.2f%n", bank.get(id).getBalance());
    }

    private static void balance() {
        System.out.print("Account ID: "); String id = sc.nextLine().trim();
        System.out.printf("Balance: %.2f%n", bank.get(id).getBalance());
    }

    private static void list() {
        System.out.println("Accounts:");
        for (Account a : bank.all()) {
            System.out.println(" - " + a);
        }
    }
}