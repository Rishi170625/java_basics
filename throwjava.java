package java_basics;
import java.util.*;

public class throwjava {
	
	static void checkNumber() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number: ");
		int num = sc.nextInt();
		
		if(num<0) {
			throw new ArithmeticException("Negative numbers are not allowed");
		}
		
		System.out.println("Number: "+num);
		
	}
public static void main(String[]args) {
	try {
		checkNumber();
	}
	catch (ArithmeticException e) {
		System.out.println(e.getMessage());
	}
	catch (InputMismatchException e) {
		System.out.println("Invalid input!");
	}

		System.out.println("Thank You For Your Input");
	}
}

}
