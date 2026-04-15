package org.example.model;

public class Customer {
    private int id;
    private int acc_no;
    private String name;
    private double balance;

    public Customer(){}

    public Customer(int id, int acc_no, String name, double balance) {
        this.id = id;
        this.acc_no = acc_no;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(int acc_no) {
        this.acc_no = acc_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", acc_no=" + acc_no +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }
}
