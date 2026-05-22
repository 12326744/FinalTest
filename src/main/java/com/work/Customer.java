package com.work;

class Customer extends Person {

    private long accountNumber;
    private double balance;
    private boolean loanTaken;
    private double salary;

    public Customer(int personId, String name, String phoneNumber,
                    long accountNumber, double balance,
                    double salary, boolean loanTaken) {

        super(personId, name, phoneNumber);

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.salary = salary;
        this.loanTaken = loanTaken;
    }

    public int getPersonId() {
        return personId;
    }

    public String getName() {
        return name;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isLoanTaken() {
        return loanTaken;
    }

    public void setLoanTaken(boolean loanTaken) {
        this.loanTaken = loanTaken;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    void displayDetails() {

        System.out.println("Customer ID : " + personId);
        System.out.println("Name        : " + name);
        System.out.println("Phone       : " + phoneNumber);
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Balance     : ₹" + balance);
        System.out.println("Salary      : ₹" + salary);
        System.out.println("Loan Taken  : " + loanTaken);
    }
}