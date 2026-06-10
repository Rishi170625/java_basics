package java_basics;
import java.util.*;

class LoginMethod{
	
	public String username;
	public String password;
	public int age;
	public String dept;
	public double salary;

	LoginMethod(String username,String password,int age,String dept, double salary){
		this.username = username;
		this.password = password;
		this.age = age;
		this.dept = dept;
		this.salary = salary;
	}
	void namechange(String newName) {
		username=newName;
		
		System.out.println("Updated Name: " + username);
	}
	void passwordchange(String newPassword) {
		password=newPassword;
		
		System.out.println("Updated Password: " + username);
	}
	void agechange(int newAge) {
		age=newAge;
		
		System.out.println("Updated Age: " + username);
	}
	void deptchange(String newDept) {
		dept=newDept;
		
		System.out.println("Updated Department: " + username);
	}
	void salarychange(double newSalary) {
		salary=newSalary;
		
		System.out.println("Updated Salary: " + username);
	}
	
	void display() {
		System.out.println("------User Details------");
		System.out.println("Name: " + username);
		System.out.println("Age: " + age);
		System.out.println("Department: " + dept);
		System.out.println("Salary: " + salary);
		
	}
}
class Student extends LoginMethod{
	int student_joining_year= 2026;
	
	
	Student(String username,String password, int age, String dept, double salary){
		super(username, password, age, dept, salary);
	}
	@Override
	void display() {
		super.display();
		System.out.println("Joining Year: " + student_joining_year);
	}
}
	

public class Login {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("Enter Your Name: ");
			String username = sc.nextLine();
			
			System.out.print("Create Your Password: ");
			String password = sc.nextLine();
			
			System.out.print("Enter Your Age: ");
			int age = sc.nextInt();
			
			sc.nextLine();
			
			System.out.print("Enter Your Department: ");
			String dept = sc.nextLine();
			
			System.out.print("Enter Your Salary: ");
			double salary = sc.nextDouble();
			
			Student user = new Student(username, password, age, dept, salary);
			
			int choice;
			
			do {
				System.out.println("\n====== Edit Options ======");
                System.out.println("1. Change Name");
                System.out.println("2. Change Password");
                System.out.println("3. Change Age");
                System.out.println("4. Change Department");
                System.out.println("5. Change Salary");
                System.out.println("6. Display Details");
                System.out.println("7. Exit");
                
                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                
                sc.nextLine();
				
                switch(choice) {
                
                case 1:
                	System.out.print("Enter Your New Name: ");
                	String changeName = sc.nextLine();
                	
                	user.namechange(changeName);
                	
                	break;
                	
                case 2:
                	System.out.print("Enter Your New Password: ");
                	String changepassword = sc.nextLine();
                	
                	user.passwordchange(changepassword);
                	
                	break;
                	
                case 3:
                	System.out.print("Enter Your Current Age: ");
                	int changeage = sc.nextInt();
                	
                	user.agechange(changeage);
                	
                	break;
                	
                case 4:
                	System.out.print("Enter Your New Department: ");
                	String changedept = sc.nextLine();
                	
                	user.deptchange(changedept);
                	
                	break;
                	
                case 5:
                	System.out.print("Enter Your Current Salary: ");
                	double chnagesalary = sc.nextDouble();
                	
                	user.salarychange(chnagesalary);
                	
                	break;
                
                case 6:
                	user.display();
                	
                	break;
                	
                default:
                	System.out.println("Invalid Option");
                	
                }
			}while(choice != 7);
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid Input Type");
			}
			catch(ArithmeticException e) {
				System.out.println(e.getMessage());
			}
			catch(IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
			finally {
				sc.close();
				System.out.println("Banking Application Closed");
			}
	}

}
