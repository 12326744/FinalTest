package com.work;

import java.io.*;
import java.util.*;

class FileHandler {

    public static void saveCustomers(HashMap<Integer, Customer> customers) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter("customers.txt"));

            for (Customer c : customers.values()) {

                bw.write(c.getPersonId() + "," +
                        c.getName() + "," +
                        c.phoneNumber + "," +
                        c.getAccountNumber() + "," +
                        c.getBalance() + "," +
                        c.getSalary() + "," +
                        c.isLoanTaken());

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveLoans(ArrayList<Loan> loans) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter("loans.txt"));

            for (Loan l : loans) {
                bw.write(l.toString());
                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void saveTransactions(LinkedList<String> transactions) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter("transactions.txt"));

            for (String t : transactions) {
                bw.write(t);
                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}