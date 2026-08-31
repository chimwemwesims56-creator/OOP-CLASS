package com.zut;

public class BankAccount {
    public static void main(String[] args){}

     public String accountHolder;
     public double balance;
     
     public void deposit(double amount) {
        this.balance = this.balance + amount;
    }
     public void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient funds");
            return;
        }
        this.balance = this.balance - amount;
    }
} 


   
