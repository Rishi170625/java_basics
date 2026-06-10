package java_basics;
public class demo {
    public static void main(String[] args) {
        
        
        int a1 = 10, b1 = 3;
        System.out.println("1. a/b = " + (a1 / b1) + ", a%b = " + (a1 % b1));

        
        int a2 = 5;
        int result2 = a2++ + ++a2;
        System.out.println("2. a++ + ++a = " + result2);

       
        int a3 = 7, b3 = 5;
        boolean result3 = (a3 > b3 && a3 < 10);
        System.out.println("3. a > b && a < 10 = " + result3);

        
        int a4 = 4, b4 = 4;
        System.out.println("4. a == b is " + (a4 == b4) + ", a != b is " + (a4 != b4));

        
        int a5 = 6;
        int result5 = a5++ + a5++ + ++a5;
        System.out.println("5. a++ + a++ + ++a = " + result5);

        
        int a6 = 12, b6 = 4;
        System.out.println("6. a / b + a % b = " + (a6 / b6 + a6 % b6));

        
        int x7 = 10, y7 = 20;
        System.out.println("7. x < y || x > 5 = " + (x7 < y7 || x7 > 5));

        
        int a8 = 8, b8 = 2;
        System.out.println("8. a * b + a / b = " + (a8 * b8 + a8 / b8));

        
        int a9 = 5;
        int result9 = ++a9 + ++a9;
        System.out.println("9. ++a + ++a = " + result9);

        
        int a10 = 10, b10 = 20;
        System.out.println("10. !(a > b) = " + !(a10 > b10));
    }
}