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
public class LargeBusiness extends Adult {
    
    private String businessName;
    private String businessNumber;
    private double annualRevenue;
    private String industry;

    public LargeBusiness(String clientId, String name, String address, String email,
                         String phone, Date dateOfBirth, String sin,
                         String businessName, String businessNumber, 
                         double annualRevenue, String industry) {
        super(clientId, name, address, email, phone, dateOfBirth, sin);
        this.businessName = businessName;
        this.businessNumber = businessNumber;
        this.annualRevenue = annualRevenue;
        this.industry = industry;
    }

    public String getBusinessName() { return businessName; }
    public String getBusinessNumber() { return businessNumber; }
    public double getAnnualRevenue() { return annualRevenue; }
    public String getIndustry() { return industry; }
    
}
