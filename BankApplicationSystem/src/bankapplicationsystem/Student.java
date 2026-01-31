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
public class Student extends BMOClient {
    
    private String studentId;
    private String institution;
    private Date expectedGraduation;

    public Student(String clientId, String name, String address, String email,
                   String phone, String studentId, String institution, Date expectedGraduation) {
        super(clientId, name, address, email, phone);
        this.studentId = studentId;
        this.institution = institution;
        this.expectedGraduation = expectedGraduation;
    }

    public String getStudentId() { return studentId; }
    public String getInstitution() { return institution; }
    public Date getExpectedGraduation() { return expectedGraduation; }
    
}
