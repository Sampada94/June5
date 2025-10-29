package Polymorphism;

public class Method_Overloading {

	public static void main(String[] args) {
		
		// method name same but differnt i/p parameter with differnt data type
		// static and non static method can be overload 
		
		
		Method_Overloading.Test1();
		Method_Overloading.Test1(100);
		Method_Overloading.Test1("Sampada",31);
		Method_Overloading.Test1(5,10,15);
		
		Method_Overloading ref=new Method_Overloading();
		ref.Test1("9172370034");
		ref.Test1(99, 55);

	}
	public static void Test1() {
		System.out.println("zero input parameter");
	}
	public static void Test1(int A) {
		System.out.println("One input parameter : "+" " +A);
	}
	public static void Test1(String name,int Age) {
		System.out.println("Two input parameter : "+" " +name+" "+Age);
	}
	public static void Test1(int A,int Y,int X) {
		System.out.println("Three input parameter : "+" " +A+" "+Y+" "+X);
	}
	
	public void Test1(String Mob) {
		System.out.println("Mobile No. : "+Mob);
	}

	public void Test1(int P,int Q) {
		System.out.println("Two input parameter : "+P+" "+Q);
	}
	
}
