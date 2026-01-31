/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

/**
 *
 * @author demi
 */
public class SavingsAccount extends Account {
 
   private double interestRate;
   private String nickname;

    public SavingsAccount(String accountNumber, double balance, BMOClient owner, double interestRate) {
        super(accountNumber, balance, owner);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public String getAccountType() { return "SavingsAccount"; }

    @Override
    public String toString() {
        String name = (nickname != null) ? " (" + nickname + ")" : "";
        return super.toString() + name + " Interest Rate: " + (interestRate * 100) + "%";
    }
    
}
