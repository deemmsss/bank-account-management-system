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
public class Individual extends Adult {
    
    private String occupation;
    private String employerName;

    public Individual(String clientId, String name, String address, String email,
                      String phone, Date dateOfBirth, String sin,
                      String occupation, String employerName) {
        super(clientId, name, address, email, phone, dateOfBirth, sin);
        this.occupation = occupation;
        this.employerName = employerName;
    }

    public String getOccupation() { return occupation; }
    public String getEmployerName() { return employerName; }
    
}
