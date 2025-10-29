package Practice;

public class Variable_17_9 {

	int X=500;
	static int Y =1000;
	static String Add="Mabhale";
	
	public static void main(String[ ] args) {
		
		int A=100;
		String Name="Sampada";
		 System.out.println(A);
		 System.out.println(Name);
		 
		 Variable_17_9 Ref=new Variable_17_9();
		 System.out.println(Ref.X);

		 System.out.println(Ref.Y);
		
		 System.out.println(Ref.Add);
		
		 Ref.Demo();
	
		 Variable_17_9.Test();
		 Ref.Test();
		 
		 
		 Variable_17_9_differntclass Var=new Variable_17_9_differntclass();
		 System.out.println(Var.M);
		 System.out.println(Variable_17_9_differntclass.N);
		 
		 
		
	}
	public void Demo() {
		
		int P =2000;
		System.out.println(P);
	}
public static void Test() {
	String Class="Velocity";
	System.out.println(Class);
}
}
