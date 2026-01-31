/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author demi
 */
public abstract class Account {
    
    private static Set<String> allAccountNumbers = new HashSet<>();
    
    private String accountNumber;
    private double balance;
    private Date openDate;
    private BMOClient owner;

    public Account(String accountNumber, double balance, BMOClient owner) {
        if (allAccountNumbers.contains(accountNumber)) {
            throw new IllegalArgumentException("Error: Account number must be unique. " + accountNumber + " already exists.");
        }
        if (owner == null) {
            throw new IllegalArgumentException("Error: Account must have an owner (multiplicity 1).");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.openDate = new Date();
        this.owner = owner;
        allAccountNumbers.add(accountNumber);
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public Date getOpenDate() { return openDate; }
    public BMOClient getOwner() { return owner; }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
        }
    }

    protected static void removeAccountNumber(String accountNumber) {
        allAccountNumbers.remove(accountNumber);
    }

    public boolean addOwner(BMOClient newOwner) {
        if (newOwner == null) {
            System.out.println("Error: Cannot set null owner.");
            return false;
        }
        if (this.owner != null) {
            this.owner.removeAccountInternal(this);
        }
        this.owner = newOwner;
        newOwner.addAccountInternal(this);
        System.out.println("Success: Account " + accountNumber + " transferred to " + newOwner.getName());
        return true;
    }

    public boolean removeOwner() {
        System.out.println("Error: Cannot remove owner. Account must have exactly one owner (multiplicity 1).");
        return false;
    }

    public void listOwner() {
        System.out.println("=== Owner of Account " + accountNumber + " ===");
        System.out.println("  - " + owner);
    }

    public abstract String getAccountType();

    @Override
    public String toString() {
        return getAccountType() + " [" + accountNumber + "] Balance: $" + balance;
    }
}
