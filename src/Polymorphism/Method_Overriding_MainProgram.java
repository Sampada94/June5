package Polymorphism;

public class Method_Overriding_MainProgram {

	public static void main(String[] args) {
		
		// Static polymorphism or compile time 
		Method_Overriding_Car C1=new Method_Overriding_Car();
		C1.Start();  //Start the car   '
		C1.Stop();
		
		System.out.println(" ");
		
		Method_Overriding_Baleno C2=new Method_Overriding_Baleno();
		C2.Start();  //Start the Baleno
		C2.Refil();
		C2.Stop();
		
		System.out.println(" ");
		
		Method_Overriding_Car C3=new Method_Overriding_Baleno();
		C3.Start(); //Start the Baleno
		C3.Stop();
		
		
		
		

	}

}
