package java_basics;
import java.util.Scanner;

public class third{
   private Scanner sc;
   private String name;
   private long register_no;
   private String dept;
   private String college;
   
   
   public third(){
   this.sc=new Scanner(System.in);
   }
   public void studentDetails() {
	    System.out.print("Enter Your Name: ");
	    this.name = sc.nextLine();
	    System.out.print("Enter Your Register Number: ");
	    this.register_no = Long.parseLong(sc.nextLine());
	    System.out.print("Enter Your Department: ");
	    this.dept = sc.nextLine();
	    System.out.print("Enter Your College Name: ");
	    this.college = sc.nextLine(); 
	}
   
	    public static void main(String[] args) {
	        
	        third td=new third();
	        td.studentDetails();

	        System.out.println("Name: " + td.name);
	        System.out.println("Register Number: " + td.register_no);
	        System.out.println("Department: " + td.dept);
	        System.out.println("College Name: " + td.college);
	    }
	}
