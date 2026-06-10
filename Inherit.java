package java_basics;


class Animals{
	void eat() {
		System.out.println("This Animal Eats Veg and Also Non-Veg");
	}
}
class Dog extends Animals{
	void bark() {
		System.out.println("This Animal Barks");
	}
}
class Weep extends Dog{
	void weep() {
		System.out.println("This Dog weeps");
	}
}
public class Inherit {
	public static void main(String[]args) {
		Weep mydog = new Weep();
		mydog.bark();
		mydog.eat();
		mydog.weep();
		
		
	}

}
