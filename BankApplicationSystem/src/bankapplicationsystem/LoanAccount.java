/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapplicationsystem;

/**
 *
 * @author demi
 */
public class LoanAccount extends Account {
    
    private double interestRate;
    private double loanAmount;
    private int termMonths;
    // Note: No nickname field - loan accounts cannot have nicknames

    public LoanAccount(String accountNumber, double loanAmount, BMOClient owner, 
                       double interestRate, int termMonths) {
        super(accountNumber, -loanAmount, owner);
        this.interestRate = interestRate;
        this.loanAmount = loanAmount;
        this.termMonths = termMonths;
    }

    public double getInterestRate() { return interestRate; }
    public double getLoanAmount() { return loanAmount; }
    public int getTermMonths() { return termMonths; }

    public double calculatePayment() {
        double monthlyRate = interestRate / 12;
        return loanAmount * (monthlyRate * Math.pow(1 + monthlyRate, termMonths)) 
               / (Math.pow(1 + monthlyRate, termMonths) - 1);
    }

    @Override
    public String getAccountType() { return "LoanAccount"; }

    @Override
    public String toString() {
        return super.toString() + " Loan Amount: $" + loanAmount + 
               " Interest Rate: " + (interestRate * 100) + "% Term: " + termMonths + " months";
    }
    
}
