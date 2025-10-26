package com.example.bank;

import java.util.*;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public Account open(String id, String owner, double initial) {
        if (accounts.containsKey(id)) throw new IllegalArgumentException("Account ID already exists");
        Account a = new Account(id, owner, initial);
        accounts.put(id, a);
        return a;
    }

    public Account get(String id) {
        Account a = accounts.get(id);
        if (a == null) throw new NoSuchElementException("No such account: " + id);
        return a;
    }

    public Collection<Account> all() { return accounts.values(); }
}