package org.example.service;

import org.example.model.Customer;
import org.example.repo.CustomerRepo;

import java.util.List;

public class CustomerService {

    private CustomerRepo repo;

    public void setRepo(CustomerRepo repo) {
        this.repo = repo;
    }

    public void addCustomer(Customer customer) {
        int result = repo.save(customer);

        if (result > 0) {
            System.out.println("Customer added successfully");
        } else {
            System.out.println("Failed to add customer");
        }
    }

    public void deposit(int accNo, double amount) {
        Customer customer = repo.findByAccNo(accNo);

        if(customer == null){
            System.out.println("Account not Found");
            return;
        }

        double newBalance = customer.getBalance() + amount;
        repo.updateBalance(accNo, newBalance);

        System.out.println("Amount deposited successfully");
        System.out.println("Updated Balance: " + newBalance);
    }

    public void withdraw(int accNo, double amount) {
        Customer customer = repo.findByAccNo(accNo);

        if(customer == null){
            System.out.println("Account not Found");
            return;
        }

        if (customer.getBalance() < amount) {
            System.out.println("Insufficient balance");
            return;
        }

        double newBalance = customer.getBalance() - amount;
        repo.updateBalance(accNo, newBalance);

        System.out.println("Amount withdrawn successfully");
        System.out.println("Updated Balance: " + newBalance);
    }

    public void transfer(int fromAccNo, int toAccNo, double amount) {
        Customer sender = repo.findByAccNo(fromAccNo);
        Customer receiver = repo.findByAccNo(toAccNo);

        if(sender == null){
            System.out.println("Sender Account not Found");
            return;
        }

        if(receiver == null){
            System.out.println("Receiver Account not Found");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient balance in sender account");
            return;
        }

        double senderBalance = sender.getBalance() - amount;
        double receiverBalance = receiver.getBalance() + amount;

        repo.updateBalance(fromAccNo, senderBalance);
        repo.updateBalance(toAccNo, receiverBalance);

        System.out.println("Amount transferred successfully");
    }

    public void showAllCustomers() {
        List<Customer> customers = repo.findAll();

        if (customers.isEmpty()){
            System.out.println("No Data Found");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    public void enquireCustomer(int accNo) {
        Customer customer = repo.findByAccNo(accNo);

        if(customer == null){
            System.out.println("Account not Found");
            return;
        }

        System.out.println(customer);
    }

}