/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author demi
 */
public class Reward {
    
    private String rewardId;
    private String name;
    private String description;
    private int pointsCost;
    private String category;
    private boolean available;
    private LoyaltyProgram program;
    private List<Purchase> purchases;

    public Reward(String rewardId, String name, String description, int pointsCost, String category) {
        this.rewardId = rewardId;
        this.name = name;
        this.description = description;
        this.pointsCost = pointsCost;
        this.category = category;
        this.available = true;
        this.purchases = new ArrayList<>();
    }

    public String getRewardId() { return rewardId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPointsCost() { return pointsCost; }
    public String getCategory() { return category; }
    public LoyaltyProgram getProgram() { return program; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    protected void setProgram(LoyaltyProgram program) { this.program = program; }

    public boolean add(Object obj) {
        if (obj instanceof Purchase) {
            return addPurchase((Purchase) obj);
        }
        System.out.println("Error: Invalid object type for Reward association.");
        return false;
    }

    public boolean remove(Object obj) {
        if (obj instanceof Purchase) {
            return removePurchase((Purchase) obj);
        }
        System.out.println("Error: Invalid object type for Reward association.");
        return false;
    }

    public void list() {
        listPurchases();
        listProgram();
    }

    public void listProgram() {
        System.out.println("=== Program for Reward " + name + " ===");
        if (program == null) {
            System.out.println("No program assigned.");
        } else {
            System.out.println("  - " + program);
        }
    }

    public boolean addPurchase(Purchase purchase) {
        if (purchase == null) {
            System.out.println("Error: Cannot add null purchase.");
            return false;
        }
        if (purchases.contains(purchase)) {
            System.out.println("Error: Purchase already linked to this reward.");
            return false;
        }
        purchases.add(purchase);
        System.out.println("Success: Purchase added to reward '" + name + "'.");
        return true;
    }

    protected void addPurchaseInternal(Purchase purchase) {
        if (!purchases.contains(purchase)) {
            purchases.add(purchase);
        }
    }

    public boolean removePurchase(Purchase purchase) {
        if (purchase == null) {
            System.out.println("Error: Cannot remove null purchase.");
            return false;
        }
        if (!purchases.contains(purchase)) {
            System.out.println("Error: Purchase not found for this reward.");
            return false;
        }
        purchases.remove(purchase);
        System.out.println("Success: Purchase removed from reward '" + name + "'.");
        return true;
    }

    protected void removePurchaseInternal(Purchase purchase) {
        purchases.remove(purchase);
    }

    public void listPurchases() {
        System.out.println("=== Purchases for Reward '" + name + "' ===");
        if (purchases.isEmpty()) {
            System.out.println("No purchases found.");
        } else {
            for (Purchase p : purchases) {
                System.out.println("  - " + p);
            }
        }
    }

    public List<Purchase> getPurchases() {
        return new ArrayList<>(purchases);
    }

    @Override
    public String toString() {
        return "Reward: " + name + " (" + pointsCost + " pts) - " + category + (available ? " [Available]" : " [Unavailable]");
    }
    
}
