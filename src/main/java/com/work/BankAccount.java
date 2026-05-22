package com.work;

class BankAccount {

    public void deposit(Customer customer, double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }

        customer.setBalance(customer.getBalance() + amount);
    }

    public void withdraw(Customer customer, double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }

        if (amount > customer.getBalance()) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        customer.setBalance(customer.getBalance() - amount);
    }
}