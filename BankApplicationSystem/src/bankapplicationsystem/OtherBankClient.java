/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

/**
 *
 * @author demi
 */
public class OtherBankClient extends Client {
    
    private String primaryBank;
    private String relationshipType;

    public OtherBankClient(String clientId, String name, String address, String email,
                           String phone, String primaryBank, String relationshipType) {
        super(clientId, name, address, email, phone);
        this.primaryBank = primaryBank;
        this.relationshipType = relationshipType;
    }

    public String getPrimaryBank() { return primaryBank; }
    public String getRelationshipType() { return relationshipType; }

    @Override
    public boolean add(Object obj) {
        System.out.println("Error: OtherBankClient does not participate in any associations.");
        return false;
    }

    @Override
    public boolean remove(Object obj) {
        System.out.println("Error: OtherBankClient does not participate in any associations.");
        return false;
    }

    @Override
    public void list() {
        System.out.println("=== OtherBankClient: " + getName() + " ===");
        System.out.println("This client type does not participate in any associations.");
        System.out.println("Primary Bank: " + primaryBank);
        System.out.println("Relationship Type: " + relationshipType);
    }
    
}
