//Task 1: Check Voting Age
//👉 Question
//
//Create a method checkVote(int age)
//
//If age < 18 → throw exception
//Else print "Eligible"

package java_basics;
import java.util.*;

public class agevalidation {
	
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your age: ");
		int age = sc.nextInt();
		
		if(age<18) {
			throw new IllegalArgumentException("You are eligible");
		}
	}

}
