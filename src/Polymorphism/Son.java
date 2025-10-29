package Polymorphism;

public class Son extends Father {

	public static void main(String[] args) {
		
		Son S =new Son();
		S.Home();
		S.Land();
		S.Bike();
		S.Car();
		
		
		System.out.println("  ");
		
		Father F=new Father();
		F.Home();
		F.Land();
		F.Car();
		
		System.out.println("  ");
		
		Father SF =new Son();
		SF.Home(); // override nonstatic method so op is Son home
		SF.Land();   // Land method is override but this is static method so we cant override static method 
		// so op of land method is from faher super class ie Father Land
		SF.Car(); // this method present in father super class so op is Father car.
//		SF.Bike(); // bike method is not present in father so we cant called it.
		
		
		

	}

	public void Home() {
		System.out.println("Son home");
	}

	public static void Land() {
		System.out.println("Son Land");
	}

	public void Bike() {
		System.out.println("Son Bike");
	}

}
