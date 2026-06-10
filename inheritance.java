package java_basics;
import java.util.Scanner;

class basic_calc {
    
    int num1, num2;

    
    basic_calc() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Num1: ");
        num1 = sc.nextInt();

        System.out.print("Enter Num2: ");
        num2 = sc.nextInt();

        
    }
}


class add extends basic_calc {
    void printAdd() {
        System.out.println("Addition: " + (num1 + num2));
    }
}


class sub extends basic_calc {
    void printSub() {
        System.out.println("Subtraction: " + (num1 - num2));
    }
}


class mul extends basic_calc {
    void printMul() {
        System.out.println("Multiplication: " + (num1 * num2));
    }
}


class div extends basic_calc {
    void printDiv() {
        System.out.println("Division: " + (num1 / num2));
    }
}


public class inheritance {
    
    public static void main(String[] args) {

        add a = new add();
        a.printAdd();

        sub s = new sub();
        s.printSub();

        mul m = new mul();
        m.printMul();

        div d = new div();
        d.printDiv();
    }
}