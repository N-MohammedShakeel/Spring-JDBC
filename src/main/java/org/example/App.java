package org.example;

import org.example.model.Customer;
import org.example.service.CustomerService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        CustomerService service = (CustomerService) context.getBean("service");
        Scanner sc = new Scanner(System.in);

        boolean isNotExit = true;

        while (isNotExit) {
            System.out.println();
            System.out.println("1. Add Customer");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Transfer Amount");
            System.out.println("5. Show All Customers");
            System.out.println("6. Enquire Customer Details");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    Customer customer = new Customer(id, accNo, name, balance);
                    service.addCustomer(customer);
                    break;
                }

                case 2: {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double depositAmount = sc.nextDouble();

                    service.deposit(accNo, depositAmount);
                    break;
                }

                case 3: {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    double withdrawAmount = sc.nextDouble();

                    service.withdraw(accNo, withdrawAmount);
                    break;
                }

                case 4: {
                    System.out.print("Enter Sender Account Number: ");
                    int fromAccNo = sc.nextInt();

                    System.out.print("Enter Receiver Account Number: ");
                    int toAccNo = sc.nextInt();

                    System.out.print("Enter Amount to Transfer: ");
                    double transferAmount = sc.nextDouble();

                    service.transfer(fromAccNo, toAccNo, transferAmount);
                    break;
                }

                case 5: {
                    service.showAllCustomers();
                    break;
                }

                case 6: {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    service.enquireCustomer(accNo);
                    break;
                }

                case 7: {
                    System.out.println("Thank you");
                    isNotExit = false;
                    break;
                }

                default: {
                    System.out.println("Invalid choice");
                }
            }
        }
    }
}