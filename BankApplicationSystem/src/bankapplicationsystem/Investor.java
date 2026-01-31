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
public class Investor extends Adult {
    
    private String investmentProfile;
    private String riskTolerance;

    public Investor(String clientId, String name, String address, String email,
                    String phone, Date dateOfBirth, String sin,
                    String investmentProfile, String riskTolerance) {
        super(clientId, name, address, email, phone, dateOfBirth, sin);
        this.investmentProfile = investmentProfile;
        this.riskTolerance = riskTolerance;
    }

    public String getInvestmentProfile() { return investmentProfile; }
    public String getRiskTolerance() { return riskTolerance; }
    
}
