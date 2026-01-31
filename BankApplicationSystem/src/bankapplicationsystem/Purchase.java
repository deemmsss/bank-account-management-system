/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

import java.util.Date;

/**
 *
 * @author demi
 */
public class Purchase {
    
    private String purchaseId;
    private Date purchaseDate;
    private int pointsSpent;
    private Reward reward;
    private LoyaltyMembership membership;

    public Purchase(String purchaseId, Reward reward, LoyaltyMembership membership) {
        if (reward == null) {
            throw new IllegalArgumentException("Error: Purchase must be for a reward (multiplicity 1)");
        }
        if (membership == null) {
            throw new IllegalArgumentException("Error: Purchase must belong to a membership (multiplicity 1)");
        }
        this.purchaseId = purchaseId;
        this.purchaseDate = new Date();
        this.pointsSpent = reward.getPointsCost();
        this.reward = reward;
        this.membership = membership;
    }

    public String getPurchaseId() { return purchaseId; }
    public Date getPurchaseDate() { return purchaseDate; }
    public int getPointsSpent() { return pointsSpent; }
    public Reward getReward() { return reward; }
    public LoyaltyMembership getMembership() { return membership; }

    public String getPurchaseDetails() {
        return "Purchase " + purchaseId + ": " + reward.getName() + " for " + pointsSpent + " points on " + purchaseDate;
    }

    public boolean add(Object obj) {
        if (obj instanceof Reward) {
            return addReward((Reward) obj);
        } else if (obj instanceof LoyaltyMembership) {
            return addMembership((LoyaltyMembership) obj);
        }
        System.out.println("Error: Invalid object type for Purchase association.");
        return false;
    }

    public boolean remove(Object obj) {
        if (obj instanceof Reward) {
            return removeReward();
        } else if (obj instanceof LoyaltyMembership) {
            return removeMembership();
        }
        System.out.println("Error: Invalid object type for Purchase association.");
        return false;
    }

    public void list() {
        listReward();
        listMembership();
    }

    public boolean addReward(Reward newReward) {
        if (newReward == null) {
            System.out.println("Error: Cannot set null reward.");
            return false;
        }
        this.reward.removePurchaseInternal(this);
        this.reward = newReward;
        newReward.addPurchaseInternal(this);
        System.out.println("Success: Purchase reward changed to '" + newReward.getName() + "'.");
        return true;
    }

    public boolean removeReward() {
        System.out.println("Error: Cannot remove reward. Purchase must have exactly one reward (multiplicity 1).");
        return false;
    }

    public void listReward() {
        System.out.println("=== Reward for Purchase " + purchaseId + " ===");
        System.out.println("  - " + reward);
    }

    public boolean addMembership(LoyaltyMembership newMembership) {
        if (newMembership == null) {
            System.out.println("Error: Cannot set null membership.");
            return false;
        }
        this.membership = newMembership;
        System.out.println("Success: Purchase membership changed.");
        return true;
    }

    public boolean removeMembership() {
        System.out.println("Error: Cannot remove membership. Purchase must belong to exactly one membership (multiplicity 1).");
        return false;
    }

    public void listMembership() {
        System.out.println("=== Membership for Purchase " + purchaseId + " ===");
        System.out.println("  - " + membership);
    }

    @Override
    public String toString() {
        return getPurchaseDetails();
    }
}
