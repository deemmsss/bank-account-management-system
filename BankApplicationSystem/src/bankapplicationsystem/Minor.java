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
public class Minor extends BMOClient {
    
    private Date dateOfBirth;
    private String guardianName;

    public Minor(String clientId, String name, String address, String email, 
                 String phone, Date dateOfBirth, String guardianName) {
        super(clientId, name, address, email, phone);
        this.dateOfBirth = dateOfBirth;
        this.guardianName = guardianName;
    }

    public Date getDateOfBirth() { return dateOfBirth; }
    public String getGuardianName() { return guardianName; }

    public int getAge() {
        long diff = new Date().getTime() - dateOfBirth.getTime();
        return (int) (diff / (1000L * 60 * 60 * 24 * 365));
    }
    
}
