//The Personal Profile Generator
//Task: Create a program that asks for five specific details about a user: Name, Age (int), Height (double), City, and Favorite Color.
//Challenge: Instead of just printing them back, format them into a "Digital ID Card" layout using simple string concatenation and print statements.

package java_basics;

import java.util.Scanner;

public class User {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Your Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Your Age: ");
		int age = sc.nextInt();
		
		System.out.print("Enter Your Height: ");
		double height = sc. nextDouble();
		
		sc.nextLine();
		
		System.out.print("Enter Your City Name: ");
		String city = sc.nextLine();
		
		System.out.print("Enter Your Favorite Color Name: ");
		String color = sc.nextLine();
		
		System.out.println("\n\t\t\tMy Digital ID Card");
		System.out.println("=".repeat(20));
		System.out.print(name + '\n'+age + '\n'+height + '\n'+ city +'\n' +color);
		System.out.println("\n=".repeat(40));
	}
	

}
