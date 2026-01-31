/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

/**
 *
 * @author demi
 */
public class InvestmentAccount extends Account {
    
    private String nickname;
    private String riskLevel;

    public InvestmentAccount(String accountNumber, double balance, BMOClient owner, String riskLevel) {
        super(accountNumber, balance, owner);
        this.riskLevel = riskLevel;
    }

    public String getNickname() { return nickname; }
    public String getRiskLevel() { return riskLevel; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    @Override
    public String getAccountType() { return "InvestmentAccount"; }

    @Override
    public String toString() {
        String name = (nickname != null) ? " (" + nickname + ")" : "";
        return super.toString() + name + " Risk Level: " + riskLevel;
    }
    
}
