package com.oops.encapsulation;

public class Account {

    private long accNum;
    private double balance;
    private String name;

    public void setaccNum(long accNum) {
        this.accNum = accNum;
    }

    public long getaccNum() {
        return accNum;
    }
    
    public void setBal(double salbal) {
        if(salbal > 0) {
            this.balance = salbal;
        } else {
            System.out.println("Invalid balance");
        }
    }

    public double getBal() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}