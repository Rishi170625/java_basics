package java_basics;

import java.util.*;
class BankAccount {

    String name;
    int accNo;
    double balance;

    BankAccount(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amount) {

        if(amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        balance += amount;

        System.out.println("Amount Deposited Successfully");
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(double amount) {

        if(amount > balance) {
            throw new ArithmeticException("Insufficient Balance");
        }

        balance -= amount;

        System.out.println("Withdrawal Successful");
        System.out.println("Remaining Balance: " + balance);
    }

    void display() {

        System.out.println("\n------ ACCOUNT DETAILS ------");
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate = 5.0;

    SavingsAccount(String name, int accNo, double balance) {
        super(name, accNo, balance);
    }

    @Override
    void display() {

        super.display();

        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

public class BankingProject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            SavingsAccount user =
                    new SavingsAccount(name, accNo, balance);

            int choice;

            do {

                System.out.println("\n====== BANK MENU ======");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Display Details");
                System.out.println("4. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch(choice) {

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

                        System.out.println("Thank You For Banking");

                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } while(choice != 4);

        }

        catch(InputMismatchException e) {

            System.out.println("Invalid Input Type!");
        }

        catch(ArithmeticException e) {

            System.out.println(e.getMessage());
        }

        catch(IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        finally {

            sc.close();

            System.out.println("Bank Application Closed");
        }
    }
}