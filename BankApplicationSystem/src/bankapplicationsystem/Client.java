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
public abstract class Client {
    
    private String clientId;
    private String name;
    private String address;
    private String email;
    private String phone;

    public Client(String clientId, String name, String address, String email, String phone) {
        this.clientId = clientId;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }

    public String getClientId() { return clientId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void updateContactInfo(String address, String email, String phone) {
        this.address = address;
        this.email = email;
        this.phone = phone;
    }

    public abstract boolean add(Object obj);
    public abstract boolean remove(Object obj);
    public abstract void list();

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + name + " (ID: " + clientId + ")";
    }
    
}
