/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankapplicationsystem;

import java.util.Date;
import java.util.Calendar;

/**
 *
 * @author demi
 */
public class BankApplicationSystem {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   BMO BANKING SYSTEM - DEMO");
        System.out.println("========================================\n");

        // Create date helper
        Calendar cal = Calendar.getInstance();
        cal.set(1985, Calendar.MARCH, 15);
        Date adultDOB = cal.getTime();
        
        cal.set(2010, Calendar.JUNE, 20);
        Date minorDOB = cal.getTime();
        
        cal.set(2027, Calendar.MAY, 1);
        Date gradDate = cal.getTime();

        // ===== TEST CLIENT CREATION =====
        System.out.println("--- Creating Clients ---\n");
        
        Individual john = new Individual("C001", "John Smith", "123 Main St", 
            "john@email.com", "555-0101", adultDOB, "123-456-789", 
            "Software Engineer", "Tech Corp");
        System.out.println("Created: " + john);

        Investor mary = new Investor("C002", "Mary Johnson", "456 Oak Ave",
            "mary@email.com", "555-0102", adultDOB, "987-654-321",
            "Aggressive Growth", "High");
        System.out.println("Created: " + mary);

        Student alex = new Student("C003", "Alex Brown", "789 College Rd",
            "alex@university.edu", "555-0103", "STU12345", 
            "University of Toronto", gradDate);
        System.out.println("Created: " + alex);

        Minor emma = new Minor("C004", "Emma Wilson", "321 Family Lane",
            "guardian@email.com", "555-0104", minorDOB, "Parent Wilson");
        System.out.println("Created: " + emma);

        SmallBusiness bakery = new SmallBusiness("C005", "Bob's Bakery", "100 Shop St",
            "bob@bakery.com", "555-0105", adultDOB, "111-222-333",
            "Bob's Artisan Bakery", "BN123456", 15);
        System.out.println("Created: " + bakery);

        OtherBankClient prospect = new OtherBankClient("C006", "Jane Doe", "999 Other St",
            "jane@email.com", "555-0106", "TD Bank", "Potential Convert");
        System.out.println("Created: " + prospect);

        // ===== TEST ACCOUNT CREATION & ADD =====
        System.out.println("\n--- Testing Account add() ---\n");

        SavingsAccount johnSavings = new SavingsAccount("SAV001", 5000.00, john, 0.025);
        johnSavings.setNickname("Emergency Fund");
        john.add(johnSavings);

        CheckingAccount johnChecking = new CheckingAccount("CHK001", 2500.00, john, 500.00);
        johnChecking.setNickname("Daily Expenses");
        john.addAccount(johnChecking);

        LoanAccount johnLoan = new LoanAccount("LON001", 25000.00, john, 0.065, 60);
        john.add(johnLoan);

        // ===== TEST list() METHOD =====
        System.out.println("\n--- Testing list() for John ---");
        john.list();

        // ===== TEST ACCOUNT'S list() METHOD =====
        System.out.println("\n--- Testing Account's listOwner() ---");
        johnSavings.listOwner();

        // ===== TEST UNIQUE ACCOUNT NUMBER (should fail) =====
        System.out.println("\n--- Testing Unique Account Number Constraint ---");
        try {
            SavingsAccount duplicate = new SavingsAccount("SAV001", 1000.00, alex, 0.02);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // ===== TEST ACCOUNT remove() =====
        System.out.println("\n--- Testing Account remove() ---");
        john.remove(johnLoan);
        john.listAccounts();

        // ===== TEST ACCOUNT OWNER MULTIPLICITY (1) =====
        System.out.println("\n--- Testing Account Owner Multiplicity (1) ---");
        johnSavings.removeOwner();

        // ===== TEST ACCOUNT TRANSFER (change owner) =====
        System.out.println("\n--- Testing Account Transfer (addOwner) ---");
        johnSavings.addOwner(mary);
        john.listAccounts();
        mary.listAccounts();

        // ===== TEST OTHER BANK CLIENT (no associations) =====
        System.out.println("\n--- Testing OtherBankClient (no associations) ---");
        prospect.add(johnChecking);
        prospect.remove(johnChecking);
        prospect.list();

        // ===== TEST LOYALTY PROGRAM CREATION =====
        System.out.println("\n--- Testing Loyalty Program Creation ---\n");

        Reward cashback = new Reward("R001", "Cash Back $25", "Get $25 cash back", 2500, "Cash");
        Reward travel = new Reward("R002", "Travel Voucher $100", "Travel credit", 8000, "Travel");
        Reward movie = new Reward("R003", "Movie Tickets", "2 movie tickets", 1000, "Entertainment");

        LoyaltyProgram bmoRewards = new LoyaltyProgram("LP001", "BMO Rewards Plus", 
            "Earn points on every purchase", cashback);
        
        // ===== TEST LOYALTY PROGRAM add() =====
        System.out.println("\n--- Testing LoyaltyProgram add() ---");
        bmoRewards.add(travel);
        bmoRewards.add(movie);
        
        // ===== TEST LOYALTY PROGRAM list() =====
        System.out.println("\n--- Testing LoyaltyProgram list() ---");
        bmoRewards.list();

        // ===== TEST 1..* MULTIPLICITY (cannot remove last reward) =====
        System.out.println("\n--- Testing 1..* Multiplicity Constraint ---");
        bmoRewards.remove(travel);
        bmoRewards.remove(movie);
        bmoRewards.remove(cashback);
        bmoRewards.listRewards();

        // ===== TEST ENROLLMENT =====
        System.out.println("\n--- Testing Client Enrollment ---");
        bmoRewards.enrollClient(john);
        bmoRewards.enrollClient(mary);
        bmoRewards.enrollClient(alex);

        // ===== TEST 0..1 MULTIPLICITY (duplicate membership) =====
        System.out.println("\n--- Testing 0..1 Multiplicity Constraint ---");
        bmoRewards.enrollClient(john);

        // ===== TEST POINTS AND PURCHASES =====
        System.out.println("\n--- Testing Points and Purchases ---");
        LoyaltyMembership johnMembership = john.getLoyaltyMembership();
        johnMembership.earnPoints(5000);
        System.out.println("John's membership: " + johnMembership);

        johnMembership.add(movie);
        
        // ===== TEST MEMBERSHIP list() =====
        System.out.println("\n--- Testing Membership list() ---");
        johnMembership.list();

        // ===== TEST REWARD list() =====
        System.out.println("\n--- Testing Reward list() ---");
        movie.list();

        // ===== TEST PURCHASE list() =====
        System.out.println("\n--- Testing Purchase list() ---");
        Purchase johnPurchase = johnMembership.getPurchases().get(0);
        johnPurchase.list();

        // ===== TEST PURCHASE MULTIPLICITY (1) =====
        System.out.println("\n--- Testing Purchase Multiplicity (1) ---");
        johnPurchase.removeReward();
        johnPurchase.removeMembership();

        // ===== TEST INSUFFICIENT POINTS =====
        System.out.println("\n--- Testing Insufficient Points ---");
        johnMembership.add(travel);

        // ===== TEST REMOVE PURCHASE =====
        System.out.println("\n--- Testing Remove Purchase (with refund) ---");
        System.out.println("Before: " + johnMembership);
        johnMembership.remove(johnPurchase);
        System.out.println("After: " + johnMembership);

        // ===== TEST REMOVE LOYALTY MEMBERSHIP =====
        System.out.println("\n--- Testing Remove Loyalty Membership ---");
        john.listLoyaltyMembership();
        john.remove(john.getLoyaltyMembership());
        john.listLoyaltyMembership();

        // ===== FINAL SUMMARY =====
        System.out.println("\n========================================");
        System.out.println("   ALL TESTS COMPLETE");
        System.out.println("========================================");
        System.out.println("\nSummary of Multiplicity Enforcements:");
        System.out.println("  - Account must have owner (1): Enforced");
        System.out.println("  - BMOClient can have 0..1 membership: Enforced");
        System.out.println("  - LoyaltyProgram must have 1..* rewards: Enforced");
        System.out.println("  - Purchase must have reward (1): Enforced");
        System.out.println("  - Purchase must have membership (1): Enforced");
    }
    }
