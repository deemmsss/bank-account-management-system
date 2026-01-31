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
public abstract class BMOClient extends Client {
    
    private Date enrollmentDate;
    private List<Account> accounts;
    private LoyaltyMembership loyaltyMembership;

    public BMOClient(String clientId, String name, String address, String email, String phone) {
        super(clientId, name, address, email, phone);
        this.enrollmentDate = new Date();
        this.accounts = new ArrayList<>();
        this.loyaltyMembership = null;
    }

    public Date getEnrollmentDate() { return enrollmentDate; }

    @Override
    public boolean add(Object obj) {
        if (obj instanceof Account) {
            return addAccount((Account) obj);
        } else if (obj instanceof LoyaltyMembership) {
            return addLoyaltyMembership((LoyaltyMembership) obj);
        }
        System.out.println("Error: Invalid object type for BMOClient association.");
        return false;
    }

    @Override
    public boolean remove(Object obj) {
        if (obj instanceof Account) {
            return removeAccount((Account) obj);
        } else if (obj instanceof LoyaltyMembership) {
            return removeLoyaltyMembership();
        }
        System.out.println("Error: Invalid object type for BMOClient association.");
        return false;
    }

    @Override
    public void list() {
        listAccounts();
        listLoyaltyMembership();
    }

    public boolean addAccount(Account account) {
        if (account == null) {
            System.out.println("Error: Cannot add null account.");
            return false;
        }
        if (accounts.contains(account)) {
            System.out.println("Error: Account already exists for this client.");
            return false;
        }
        accounts.add(account);
        System.out.println("Success: Account " + account.getAccountNumber() + " added to " + getName());
        return true;
    }

    protected void addAccountInternal(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
        }
    }

    public boolean removeAccount(Account account) {
        if (account == null) {
            System.out.println("Error: Cannot remove null account.");
            return false;
        }
        if (!accounts.contains(account)) {
            System.out.println("Error: Account not found for this client.");
            return false;
        }
        accounts.remove(account);
        Account.removeAccountNumber(account.getAccountNumber());
        System.out.println("Success: Account " + account.getAccountNumber() + " removed.");
        return true;
    }

    protected void removeAccountInternal(Account account) {
        accounts.remove(account);
    }

    public void listAccounts() {
        System.out.println("=== Accounts for " + getName() + " ===");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : accounts) {
                System.out.println("  - " + account);
            }
        }
    }

    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }

    public boolean addLoyaltyMembership(LoyaltyMembership membership) {
        if (membership == null) {
            System.out.println("Error: Cannot add null membership.");
            return false;
        }
        if (this.loyaltyMembership != null) {
            System.out.println("Error: Client already has a loyalty membership. Multiplicity violation (0..1).");
            return false;
        }
        this.loyaltyMembership = membership;
        System.out.println("Success: Loyalty membership added for " + getName());
        return true;
    }

    public boolean removeLoyaltyMembership() {
        if (this.loyaltyMembership == null) {
            System.out.println("Error: Client does not have a loyalty membership to remove.");
            return false;
        }
        this.loyaltyMembership = null;
        System.out.println("Success: Loyalty membership removed.");
        return true;
    }

    public void listLoyaltyMembership() {
        System.out.println("=== Loyalty Membership for " + getName() + " ===");
        if (loyaltyMembership == null) {
            System.out.println("No loyalty membership found.");
        } else {
            System.out.println("  - " + loyaltyMembership);
        }
    }

    public LoyaltyMembership getLoyaltyMembership() {
        return loyaltyMembership;
    }    
}
