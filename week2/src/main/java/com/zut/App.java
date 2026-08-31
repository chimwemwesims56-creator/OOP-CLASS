package main.java.com.zut;

import com.zut.BankAccount;

public class App {
    public static void main(String[] args){
    BankAccount jacobsAccount = new BankAccount();
    BankAccount patricksAccount = new BankAccount();  
   
    jacobsAccount.accountHolder = "Jacob";
    patricksAccount.accountHolder = "patrick";
    jacobsAccount.balance = 100;
    patricksAccount.balance = 4000;
        System.out.println("Before deposit: " + jacobsAccount.balance);
    jacobsAccount.deposit(100);
        System.out.println("After deposit: " + jacobsAccount.balance);
        System.out.println(patricksAccount.balance);
    }

}
