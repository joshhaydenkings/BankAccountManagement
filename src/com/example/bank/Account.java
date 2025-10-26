package com.example.bank;

public class Account {
    private final String id;
    private String owner;
    private double balance;

    public Account(String id, String owner, double initialBalance) {
        this.id = id;
        this.owner = owner;
        this.balance = Math.max(0, initialBalance);
    }

    public String getId() { return id; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("Account{id='%s', owner='%s', balance=%.2f}", id, owner, balance);
    }
}