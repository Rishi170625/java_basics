package java_basics;

import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Your Name: ");
        String input1 = sc.nextLine();

        System.out.print("Enter Your Age: ");
        int input2 = sc.nextInt();

        System.out.print("Enter Your Qualification: ");
        String input3 = sc.nextLine();

        System.out.print("Enter Your Blood Group: ");
        String input4 = sc.nextLine();

        System.out.print("Enter Your Address: ");
        String input5 = sc.nextLine();
        	
        	System.out.println("Your Details");
        	System.out.println(input1);
        	System.out.println(input2);
        	System.out.println(input3);
        	System.out.println(input4);
        	System.out.println(input5);
    }
}
