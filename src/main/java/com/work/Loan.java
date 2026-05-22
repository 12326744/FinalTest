package com.work;

class Loan {

    private String loanId;
    private int customerId;
    private String loanType;
    private double principalAmount;
    private double rateOfInterest;
    private int timeInYears;

    public Loan(String loanId, int customerId, String loanType,
                double principalAmount,
                double rateOfInterest,
                int timeInYears) {

        this.loanId = loanId;
        this.customerId = customerId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    public double calculateSI() {
        return (principalAmount * rateOfInterest * timeInYears) / 100;
    }

    public double calculateCI() {

        return principalAmount *
                Math.pow((1 + rateOfInterest / 100), timeInYears)
                - principalAmount;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getLoanId() {
        return loanId;
    }

    @Override
    public String toString() {

        return loanId + "," +
                customerId + "," +
                loanType + "," +
                principalAmount + "," +
                rateOfInterest + "," +
                timeInYears;
    }
}