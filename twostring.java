package java_basics;
import java.util.*;

public class twostring {
	
	public static void main(String[]args) {
		
		int[] arr= {10,20,30,40,50};		
	
		int[] range = Arrays.copyOfRange(arr, 1, 4);
		System.out.println("Copy Range: " + Arrays.toString(range));

}
}