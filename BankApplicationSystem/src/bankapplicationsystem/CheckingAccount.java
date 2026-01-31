/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

/**
 *
 * @author demi
 */
public class CheckingAccount extends Account {
    
    private String nickname;
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, BMOClient owner, double overdraftLimit) {
        super(accountNumber, balance, owner);
        this.overdraftLimit = overdraftLimit;
    }

    public String getNickname() { return nickname; }
    public double getOverdraftLimit() { return overdraftLimit; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance() + overdraftLimit) {
            super.withdraw(amount);
        }
    }

    @Override
    public String getAccountType() { return "CheckingAccount"; }

    @Override
    public String toString() {
        String name = (nickname != null) ? " (" + nickname + ")" : "";
        return super.toString() + name + " Overdraft Limit: $" + overdraftLimit;
    }
    
}
