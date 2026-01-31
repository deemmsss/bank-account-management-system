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
public class Adult extends BMOClient {
    
    private Date dateOfBirth;
    private String sin;

    public Adult(String clientId, String name, String address, String email,
                 String phone, Date dateOfBirth, String sin) {
        super(clientId, name, address, email, phone);
        this.dateOfBirth = dateOfBirth;
        this.sin = sin;
    }

    public Date getDateOfBirth() { return dateOfBirth; }
    public String getSin() { return sin; }
    
}
