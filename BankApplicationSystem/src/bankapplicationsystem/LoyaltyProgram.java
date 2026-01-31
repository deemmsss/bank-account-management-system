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
public class LoyaltyProgram {
    
    private String programId;
    private String programName;
    private String description;
    private List<Reward> rewards;
    private List<LoyaltyMembership> memberships;

    public LoyaltyProgram(String programId, String programName, String description, Reward initialReward) {
        this.programId = programId;
        this.programName = programName;
        this.description = description;
        this.rewards = new ArrayList<>();
        this.memberships = new ArrayList<>();
        if (initialReward == null) {
            throw new IllegalArgumentException("Error: Program must have at least one reward (multiplicity 1..*)");
        }
        this.rewards.add(initialReward);
        initialReward.setProgram(this);
    }

    public String getProgramId() { return programId; }
    public String getProgramName() { return programName; }
    public String getDescription() { return description; }

    public boolean add(Object obj) {
        if (obj instanceof Reward) {
            return addReward((Reward) obj);
        } else if (obj instanceof LoyaltyMembership) {
            return addMembership((LoyaltyMembership) obj);
        }
        System.out.println("Error: Invalid object type for LoyaltyProgram association.");
        return false;
    }

    public boolean remove(Object obj) {
        if (obj instanceof Reward) {
            return removeReward((Reward) obj);
        } else if (obj instanceof LoyaltyMembership) {
            return removeMembership((LoyaltyMembership) obj);
        }
        System.out.println("Error: Invalid object type for LoyaltyProgram association.");
        return false;
    }

    public void list() {
        listRewards();
        listMemberships();
    }

    public boolean addReward(Reward reward) {
        if (reward == null) {
            System.out.println("Error: Cannot add null reward.");
            return false;
        }
        if (rewards.contains(reward)) {
            System.out.println("Error: Reward already exists in program.");
            return false;
        }
        rewards.add(reward);
        reward.setProgram(this);
        System.out.println("Success: Reward '" + reward.getName() + "' added to program.");
        return true;
    }

    public boolean removeReward(Reward reward) {
        if (reward == null) {
            System.out.println("Error: Cannot remove null reward.");
            return false;
        }
        if (!rewards.contains(reward)) {
            System.out.println("Error: Reward not found in program.");
            return false;
        }
        if (rewards.size() <= 1) {
            System.out.println("Error: Cannot remove last reward. Program must have at least one reward (multiplicity 1..*).");
            return false;
        }
        rewards.remove(reward);
        reward.setProgram(null);
        System.out.println("Success: Reward '" + reward.getName() + "' removed from program.");
        return true;
    }

    public void listRewards() {
        System.out.println("=== Rewards in " + programName + " ===");
        for (Reward reward : rewards) {
            System.out.println("  - " + reward);
        }
    }

    public List<Reward> getAvailableRewards() {
        List<Reward> available = new ArrayList<>();
        for (Reward r : rewards) {
            if (r.isAvailable()) {
                available.add(r);
            }
        }
        return available;
    }

    public List<Reward> getRewards() {
        return new ArrayList<>(rewards);
    }

    public boolean enrollClient(BMOClient client) {
        if (client == null) {
            System.out.println("Error: Cannot enroll null client.");
            return false;
        }
        if (client.getLoyaltyMembership() != null) {
            System.out.println("Error: Client already has a membership.");
            return false;
        }
        LoyaltyMembership membership = new LoyaltyMembership("MEM-" + System.currentTimeMillis(), this);
        memberships.add(membership);
        client.addLoyaltyMembership(membership);
        System.out.println("Success: " + client.getName() + " enrolled in " + programName);
        return true;
    }

    public boolean addMembership(LoyaltyMembership membership) {
        if (membership == null) {
            System.out.println("Error: Cannot add null membership.");
            return false;
        }
        if (memberships.contains(membership)) {
            System.out.println("Error: Membership already in program.");
            return false;
        }
        memberships.add(membership);
        System.out.println("Success: Membership added to program.");
        return true;
    }

    public boolean removeMembership(LoyaltyMembership membership) {
        if (membership == null) {
            System.out.println("Error: Cannot remove null membership.");
            return false;
        }
        if (!memberships.contains(membership)) {
            System.out.println("Error: Membership not found in program.");
            return false;
        }
        memberships.remove(membership);
        System.out.println("Success: Membership removed from program.");
        return true;
    }

    public void listMemberships() {
        System.out.println("=== Memberships in " + programName + " ===");
        if (memberships.isEmpty()) {
            System.out.println("No memberships found.");
        } else {
            for (LoyaltyMembership m : memberships) {
                System.out.println("  - " + m);
            }
        }
    }

    @Override
    public String toString() {
        return "LoyaltyProgram: " + programName + " (" + rewards.size() + " rewards)";
    }
    
}
