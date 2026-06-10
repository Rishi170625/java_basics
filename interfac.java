package java_basics;

interface Netbanking{
	void Card_details();
}

interface UPI{
	void GPay();
}

class Purchase implements Netbanking, UPI{
	
	public void Card_details(){
		
		System.out.println("Your Card Purchase is Successful ");
		
	}
	
	public void GPay() {
		
		System.out.println("Your UPI Purchase is Successful");
	}
	
}
class Banking implements Netbanking, UPI{
	
	public void Card_details(){
		
		System.out.println("Your Transaction is Successful ");
		
	}
	
	public void GPay() {
		
		System.out.println("Your UPI Transaction is Successful");
	}
	
}



public class interfac {
	public static void main(String[]args) {
		
		Banking bnk = new Banking();
		bnk.Card_details();
		bnk.GPay();
		
		Purchase purc = new Purchase();
		purc.Card_details();
		purc.GPay();
	}

}
