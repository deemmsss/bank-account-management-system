/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author demi
 */
public class LoyaltyMembership {
    
    private String membershipId;
    private int pointsBalance;
    private Date enrollmentDate;
    private String tierLevel;
    private LoyaltyProgram program;
    private List<Purchase> purchases;

    public LoyaltyMembership(String membershipId, LoyaltyProgram program) {
        if (program == null) {
            throw new IllegalArgumentException("Error: Membership must belong to a program (multiplicity 1)");
        }
        this.membershipId = membershipId;
        this.pointsBalance = 0;
        this.enrollmentDate = new Date();
        this.tierLevel = "Bronze";
        this.program = program;
        this.purchases = new ArrayList<>();
    }

    public String getMembershipId() { return membershipId; }
    public int getPointsBalance() { return pointsBalance; }
    public Date getEnrollmentDate() { return enrollmentDate; }
    public String getTierLevel() { return tierLevel; }
    public LoyaltyProgram getProgram() { return program; }

    public void earnPoints(int points) {
        if (points > 0) {
            this.pointsBalance += points;
            updateTier();
        }
    }

    public boolean redeemPoints(int points) {
        if (points > 0 && points <= pointsBalance) {
            this.pointsBalance -= points;
            updateTier();
            return true;
        }
        return false;
    }

    private void updateTier() {
        if (pointsBalance >= 10000) {
            tierLevel = "Platinum";
        } else if (pointsBalance >= 5000) {
            tierLevel = "Gold";
        } else if (pointsBalance >= 1000) {
            tierLevel = "Silver";
        } else {
            tierLevel = "Bronze";
        }
    }

    public boolean add(Object obj) {
        if (obj instanceof Purchase) {
            return addPurchase((Purchase) obj);
        } else if (obj instanceof Reward) {
            return addPurchaseForReward((Reward) obj);
        }
        System.out.println("Error: Invalid object type for LoyaltyMembership association.");
        return false;
    }

    public boolean remove(Object obj) {
        if (obj instanceof Purchase) {
            return removePurchase((Purchase) obj);
        }
        System.out.println("Error: Invalid object type for LoyaltyMembership association.");
        return false;
    }

    public void list() {
        listPurchases();
        listProgram();
    }

    public boolean addProgram(LoyaltyProgram newProgram) {
        if (newProgram == null) {
            System.out.println("Error: Cannot set null program.");
            return false;
        }
        if (this.program != null) {
            this.program.removeMembership(this);
        }
        this.program = newProgram;
        newProgram.addMembership(this);
        System.out.println("Success: Membership transferred to " + newProgram.getProgramName());
        return true;
    }

    public boolean removeProgram() {
        System.out.println("Error: Cannot remove program. Membership must belong to exactly one program (multiplicity 1).");
        return false;
    }

    public void listProgram() {
        System.out.println("=== Program for Membership " + membershipId + " ===");
        System.out.println("  - " + program);
    }

    public boolean addPurchaseForReward(Reward reward) {
        if (reward == null) {
            System.out.println("Error: Cannot purchase null reward.");
            return false;
        }
        if (!reward.isAvailable()) {
            System.out.println("Error: Reward is not available.");
            return false;
        }
        if (pointsBalance < reward.getPointsCost()) {
            System.out.println("Error: Insufficient points. Need " + reward.getPointsCost() + ", have " + pointsBalance);
            return false;
        }
        redeemPoints(reward.getPointsCost());
        Purchase purchase = new Purchase("PUR-" + System.currentTimeMillis(), reward, this);
        purchases.add(purchase);
        reward.addPurchaseInternal(purchase);
        System.out.println("Success: Purchased '" + reward.getName() + "' for " + reward.getPointsCost() + " points.");
        return true;
    }

    public boolean addPurchase(Purchase purchase) {
        if (purchase == null) {
            System.out.println("Error: Cannot add null purchase.");
            return false;
        }
        if (purchases.contains(purchase)) {
            System.out.println("Error: Purchase already exists.");
            return false;
        }
        purchases.add(purchase);
        System.out.println("Success: Purchase added.");
        return true;
    }

    public boolean removePurchase(Purchase purchase) {
        if (purchase == null) {
            System.out.println("Error: Cannot remove null purchase.");
            return false;
        }
        if (!purchases.contains(purchase)) {
            System.out.println("Error: Purchase not found.");
            return false;
        }
        earnPoints(purchase.getPointsSpent());
        purchases.remove(purchase);
        purchase.getReward().removePurchaseInternal(purchase);
        System.out.println("Success: Purchase removed and " + purchase.getPointsSpent() + " points refunded.");
        return true;
    }

    public void listPurchases() {
        System.out.println("=== Purchases for Membership " + membershipId + " ===");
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
        return "Membership [" + membershipId + "] Points: " + pointsBalance + " Tier: " + tierLevel;
    }
    
}
