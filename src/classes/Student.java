package classes;

import adapter.CurrencyAdapter;

public class Student {
    private String name;
    private String email;
    private double balance;
    private CurrencyAdapter currencyAdapter;
    
    public Student(String name, String email, double balance, CurrencyAdapter currencyAdapter) {
        this.name = name;
        this.email = email;
        this.balance = balance;
        this.currencyAdapter = currencyAdapter;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public CurrencyAdapter getCurrencyAdapter() {
        return currencyAdapter;
    }
    
    public boolean canAfford(double coursePriceUSD) {
        double coursePriceInLocalCurrency = coursePriceUSD / currencyAdapter.convertToUSD(1.0);
        return balance >= coursePriceInLocalCurrency;
    }
    
    public void deductBalance(double coursePriceUSD) {
        double coursePriceInLocalCurrency = coursePriceUSD / currencyAdapter.convertToUSD(1.0);
        balance -= coursePriceInLocalCurrency;
    }
    
    public void addBalance(double amount) {
        balance += amount;
    }
    
    public String getBalanceString() {
        return String.format("%.2f %s", balance, currencyAdapter.getCurrencySymbol());
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + getBalanceString() +
                '}';
    }
}
