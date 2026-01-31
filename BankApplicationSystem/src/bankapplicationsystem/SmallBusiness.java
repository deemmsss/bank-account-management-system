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
public class SmallBusiness extends Adult {
    
   private String businessName;
    private String businessNumber;
    private int numberOfEmployees;

    public SmallBusiness(String clientId, String name, String address, String email,
                         String phone, Date dateOfBirth, String sin,
                         String businessName, String businessNumber, int numberOfEmployees) {
        super(clientId, name, address, email, phone, dateOfBirth, sin);
        this.businessName = businessName;
        this.businessNumber = businessNumber;
        this.numberOfEmployees = numberOfEmployees;
    }

    public String getBusinessName() { return businessName; }
    public String getBusinessNumber() { return businessNumber; }
    public int getNumberOfEmployees() { return numberOfEmployees; }
    
}
