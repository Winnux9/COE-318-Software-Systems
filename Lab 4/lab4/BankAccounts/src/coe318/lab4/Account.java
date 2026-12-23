package coe318.lab4;

/**
 *
 * @author Winnux Ocampo
 */
public class Account {
    // Instance Variables
    private String n;
    private double bal;
    private int num;
    
    // Constructor
    public Account(String name, int number, double initialBalance){
        n = name;
        num = number;
        bal = initialBalance;
    }
    
    //Returns the name
    public String getName() {
        return n;
    }
    
    //Returns the balance
    public double getBalance() {
        return bal;
    }
    
    //Returns the account number
    public int getNumber() {
        return num;
    }
    
    //Deposit method
    public boolean deposit(double amount){
        if (amount > 0){
        bal += amount;
        return true;
        } else {
        return false;
        }
    }
    
    //Withdraw method
    public boolean withdraw(double amount){
        if (amount > 0 && amount <= bal){
        bal -= amount;
        return true;
        } else {
        return false;
        }
    }
    
    @Override
public String toString() {//DO NOT MODIFY
return "(" + getName() + ", " + getNumber() + ", " +
String.format("$%.2f", getBalance()) + ")";
}
       
}
