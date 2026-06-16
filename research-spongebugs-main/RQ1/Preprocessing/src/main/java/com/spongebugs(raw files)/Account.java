package com.sorald;
public class Account {
String name;
String number;
public double balance;

public Account() {
};
public void open(String accountName, String accountNumber, double openingDeposit) {
    name = accountName;
    number = accountNumber;
    balance =  openingDeposit;
}

public void withdraw(double amount) {
    if (balance > amount) {
        balance -= amount;
    }
}
public void deposit(double amount) {
    balance = balance + amount;
}
public String getName() {return name;}
public String getNumber() {return number;}
public double getBalance() {return balance;}
}

