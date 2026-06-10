package java_basics;
import java.util.*;
class BankAccount1 extends Thread
{
    int balance = 1000;

    // User-defined method
    public void checkBalance()
    {
        System.out.println("Current Balance : " + balance);
    }

    // Thread method
    public void run()
    {
        try
        {
            System.out.println("Transaction Started");

            Thread.sleep(3000);

            balance = balance + 500;

            System.out.println("500 Deposited");

            Thread.sleep(1000);

            System.out.println("Transaction Completed");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

public class Threadsleep
{
    public static void main(String[] args)
    {
        BankAccount1 b = new BankAccount1();

        // User-defined method call
        b.checkBalance();

        // Thread starts
        b.start();

        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // Check updated balance
        b.checkBalance();
    }
}


