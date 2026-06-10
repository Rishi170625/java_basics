package java_basics;
import java.util.*;

public class trycatch {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		int num=0;
		boolean success = false;
		
		for(int i = 1;i<=3;i++) {
			try {
				System.out.println("Enter Only Numbers: ");
				num = sc.nextInt();
				success = true;
				break;
				
			}
			catch(InputMismatchException e) {
				System.out.println("Wrong Input! Try Again");
				
				sc.next();
			}
		}
		
		if (success) {
			System.out.println("You Entered: "+ num);
			
		}
		else {
			System.out.println("Limit reached!");
		}
		sc.close();
	}
}

