package java_basics;
import java.util.Scanner;

public class scanner {
	public static void main(String[]args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Your Name: ");
		String name = scanner.nextLine();
		
		System.out.print("Enter your age: ");
		int age = scanner.nextInt();
		
		System.out.println("Hello! My Name is " + name + " and My Age is " + age + ".");
		
		
		
		
	}

}
