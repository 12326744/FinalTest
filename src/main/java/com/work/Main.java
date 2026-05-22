package com.work;

import java.util.*;

public class Main {

    static HashMap<Integer, Customer> customers = new HashMap<>();
    static ArrayList<Loan> loans = new ArrayList<>();
    static LinkedList<String> transactions = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 11) {

            System.out.println("\nFinNova Bank");

            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Create Loan");
            System.out.println("4. Calculate Simple Interest");
            System.out.println("5. Calculate Compound Interest");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. View Transactions");
            System.out.println("9. Search Customer");
            System.out.println("10. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        addCustomer();
                        break;

                    case 2:
                        viewCustomers();
                        break;

                    case 3:
                        createLoan();
                        break;

                    case 4:
                        calculateSI();
                        break;

                    case 5:
                        calculateCI();
                        break;

                    case 6:
                        depositMoney();
                        break;

                    case 7:
                        withdrawMoney();
                        break;

                    case 8:
                        viewTransactions();
                        break;

                    case 9:
                        searchCustomer();
                        break;

                    case 10:
                        FileHandler.saveCustomers(customers);
                        FileHandler.saveLoans(loans);
                        FileHandler.saveTransactions(transactions);

                        System.out.println("Data Saved Successfully");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void addCustomer() {

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();

        System.out.print("Enter Account Number : ");
        long acc = sc.nextLong();

        System.out.print("Enter Balance : ");
        double bal = sc.nextDouble();

        System.out.print("Enter Salary : ");
        double sal = sc.nextDouble();

        Customer c =
                new Customer(id, name, phone, acc, bal, sal, false);

        customers.put(id, c);

        System.out.println("Customer Added Successfully");
    }

    static void viewCustomers() {

        for (Customer c : customers.values()) {
            c.displayDetails();
        }
    }

    static void createLoan() throws InvalidLoanException {

        System.out.print("Enter Customer ID : ");
        int cid = sc.nextInt();

        Customer c = customers.get(cid);

        if (c == null) {
            System.out.println("Customer Not Found");
            return;
        }

        double maxLoan = 0;

        if (c.getSalary() < 25000) {
            maxLoan = 200000;
        } else if (c.getSalary() <= 50000) {
            maxLoan = 500000;
        } else {
            maxLoan = 1000000;
        }

        System.out.print("Enter Loan ID : ");
        String lid = sc.next();

        sc.nextLine();

        System.out.print("Enter Loan Type : ");
        String type = sc.nextLine();

        System.out.print("Enter Principal Amount : ");
        double amount = sc.nextDouble();

        if (amount > maxLoan) {
            throw new InvalidLoanException("Loan exceeds limit");
        }

        System.out.print("Enter Rate : ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time : ");
        int time = sc.nextInt();

        Loan loan =
                new Loan(lid, cid, type, amount, rate, time);

        loans.add(loan);

        c.setLoanTaken(true);

        transactions.add("Loan Created For Customer " + cid);

        System.out.println("Loan Created Successfully");
    }

    static void calculateSI() {

        System.out.print("Enter Principal : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;

        System.out.println("Simple Interest = ₹" + si);
    }

    static void calculateCI() {

        System.out.print("Enter Principal : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        double t = sc.nextDouble();

        double amount =
                p * Math.pow((1 + r / 100), t);

        double ci = amount - p;

        System.out.println("Compound Interest = ₹" + ci);
    }

    static void depositMoney()
            throws InvalidAmountException {

        BankAccount b = new BankAccount();

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();

        Customer c = customers.get(id);

        if (c == null) {
            System.out.println("Customer Not Found");
            return;
        }

        System.out.print("Enter Amount : ");
        double amt = sc.nextDouble();

        b.deposit(c, amt);

        transactions.add("Deposited ₹" + amt);

        System.out.println("Amount Deposited Successfully");
    }

    static void withdrawMoney()
            throws InvalidAmountException,
            InsufficientBalanceException {

        BankAccount b = new BankAccount();

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();

        Customer c = customers.get(id);

        if (c == null) {
            System.out.println("Customer Not Found");
            return;
        }

        System.out.print("Enter Amount : ");
        double amt = sc.nextDouble();

        b.withdraw(c, amt);

        transactions.add("Withdraw ₹" + amt);

        System.out.println("Amount Withdrawn Successfully");
    }

    static void viewTransactions() {

        for (String t : transactions) {
            System.out.println(t);
        }
    }

    static void searchCustomer() {

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();

        Customer c = customers.get(id);

        if (c != null) {
            c.displayDetails();
        } else {
            System.out.println("Customer Not Found");
        }
    }
}