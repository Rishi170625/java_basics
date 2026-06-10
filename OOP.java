
import java.util.Scanner;

public class OOP{
    String Name;
    int Age;

    OOP(String Name, int Age){
        this.Name = Name;
        this.Age = Age;
    }

    public void change_name(String new_name){
        this.Name = new_name;
    }

    public void change_age(int new_age){
        this.Age = new_age;
    }

    public void display(){
        System.out.println("Name: " + this.Name);
        System.out.println("Age: " + this.Age);
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String Name = sc.nextLine();
        System.out.print("Enter Age: ");
        int Age = sc.nextInt();
        sc.nextLine();

        OOP student = new OOP(Name, Age);
        student.display();
        System.out.print("Enter new Name: ");
        String new_name = sc.nextLine();
        student.change_name(new_name);
        System.out.print("Enter new Age: ");
        int new_age = sc.nextInt();
        student.change_age(new_age);
        System.out.println("Updated Information:");
        student.display();
    }
}
