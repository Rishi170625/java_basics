package java_basics;
import java.util.*;

public class MultiLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("1. Staff Login");
        System.out.println("2. Manager Login");
        System.out.println("3. Student Login");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        int attempts = 3;

        switch (choice) {

            case 1: 
                login(sc, "staff", 1111, attempts);
                break;

            case 2: 
                login(sc, "manager", 2222, attempts);
                break;

            case 3: 
                login(sc, "student", 3333, attempts);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
    public static void login(Scanner sc, String correctUser, int correctPin, int attempts) {

        while (attempts > 0) {
            try {
                System.out.print("Enter Username: ");
                String user = sc.next();

                System.out.print("Enter PIN: ");
                int pin = sc.nextInt();

                if (user.equals(correctUser) && pin == correctPin) {
                    System.out.println("Login Successful!");
                    return;
                } else {
                    attempts--;
                    System.out.println("Wrong credentials! Attempts left: " + attempts);
                }

            } catch (InputMismatchException e) {
                System.out.println("PIN must be a number!");
                sc.next(); 
                attempts--;
                System.out.println("Attempts left: " + attempts);
            }
        }

        System.out.println("Account Blocked!");
    }
}