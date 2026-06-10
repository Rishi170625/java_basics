package java_basics;


	class Animal{
		void eat() {
			System.out.println("This Animal Eats Food");
			
		}
	}	
	class Bark extends Animal{
		void bark() {
			System.out.println("This Animal Barks");
		}
	}
	public class oops {
		public static void main(String[]args) {
			Bark mydog= new Bark();
			mydog.eat();
			mydog.bark();
	}
	

}
