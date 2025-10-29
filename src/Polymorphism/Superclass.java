package Polymorphism;

public class Superclass {

	public static void main(String[] args) {
		
		Subclass S1=new Subclass();
		S1.Test();
		S1.Demo();
		
		System.out.println("  ");
		
		Superclass S2=new Superclass();
		S2.Test();
		S2.Demo();
		
		System.out.println("  ");
		
		Superclass S3=new Subclass();
		S3.Test();
		S3.Demo();
		

	}

	public static void Demo() {
		System.out.println(" Super classs  demo Static method ");
	}
	public void Test() {
		System.out.println(" Super classs test Nonstatic method ");
	}

}
