package java_basics;

import java.util.*;

class BankAccount {

    String name;
    long accNo;
    double balance;

   
    BankAccount(String name, long accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    
    void delay() {
        try {
            Thread.sleep(2000); 
        }
        catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }
    }

    
    void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit Amount Must be Positive");
        }

        System.out.println("\nProcessing Deposit...");
        delay();

        balance += amount;

        System.out.println("Amount Deposited Successfully");
        System.out.println("Current Balance: " + balance);
    }

    
    void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw Amount Must be Positive");
        }

        if (amount > balance) {
            throw new ArithmeticException("Insufficient Balance");
        }

        System.out.println("\nProcessing Withdrawal...");
        delay();

        balance -= amount;

        System.out.println("Amount Withdrawn Successfully");
        System.out.println("Remaining Balance: " + balance);
    }

    
    void display() {

        System.out.println("\nFetching Account Details...");
        delay();

        System.out.println("\n======= BANK ACCOUNT DETAILS =======");
        System.out.println("Account Holder Name : " + name);
        System.out.println("Account Number      : " + accNo);
        System.out.println("Account Balance     : " + balance);
    }
}


class SavingsAccount extends BankAccount {

    double interestRate = 5.0;

    SavingsAccount(String name, long accNo, double balance) {
        super(name, accNo, balance);
    }

    @Override
    void display() {

        super.display();
        System.out.println("Interest Rate       : " + interestRate + "%");
    }
}


public class Bank {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("=================================");
            System.out.println("      WELCOME TO RK BANKINGS");
            System.out.println("=================================");

            Thread.sleep(1500);

            
            System.out.print("\nEnter Your Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Your Account Number: ");
            long accNo = sc.nextLong();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            
            SavingsAccount user = new SavingsAccount(name, accNo, balance);

            int choice;

            do {

                System.out.println("\nLoading Menu...");
                Thread.sleep(1000);

                System.out.println("\n========== BANK MENU ==========");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Display Details");
                System.out.println("4. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();

                        user.deposit(depositAmount);

                        break;

                    case 2:

                        System.out.print("Enter Withdraw Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        user.withdraw(withdrawAmount);

                        break;

                    case 3:

                        user.display();

                        break;

                    case 4:

                        System.out.println("\nThank You For Banking With Us");
                        Thread.sleep(1000);

                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } while (choice != 4);

        }

        catch (InputMismatchException e) {

            System.out.println("Invalid Input Type");
        }

        catch (ArithmeticException e) {

            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        catch (InterruptedException e) {

            System.out.println("Thread Interrupted");
        }

        finally {

            sc.close();

            System.out.println("\nBanking Application Closed");
        }
    }
}