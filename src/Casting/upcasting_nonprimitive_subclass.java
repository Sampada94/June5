package Casting;

public class upcasting_nonprimitive_subclass extends upcasting_nonprimitive_superclass {

	public static void main(String[] args) {
		
		// Upcasting
		upcasting_nonprimitive_superclass S2 =new upcasting_nonprimitive_subclass();  //up casting  
		S2.car();
		S2.home();
		S2.Demo();
		
		// sattic binding/early binding
		upcasting_nonprimitive_subclass S1=new upcasting_nonprimitive_subclass();
		S1.Test1();
		

		// downcasting - does not support - cast class expection 
//		upcasting_nonprimitive_subclass S=new upcasting_nonprimitive_superclass();
//		S.car();
		
	}
	public void Test1() {
		System.out.println("Subclass test1");
	}

}
