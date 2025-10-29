package Variable;

public class Global_static_variable {

	String  Name="Sampada Dattaram Ghadashi";
	static int Num=77;
	
	static int roll=99;
	
	public static void main(String[]args) {
		
		System.out.println(roll);
		//System.out.println(Global_static_variable.roll);
		
		Global_static_variable Obj=new Global_static_variable();
		System.out.println(Obj.Name);
		System.out.println(Num);
		
		Obj.Test1();
		Global_static_variable.Test1();
		Obj.Test2();
		
		//Global_Differntclass
		
		System.out.println(Global_DifferntClass.B);   //static variable
		System.out.println(Global_DifferntClass.Love1);  // static variable
		
		Global_DifferntClass Obj1=new Global_DifferntClass();
	
		System.out.println(Obj1.A);
		System.out.println(Obj1.Love);
		
		
	}
	public static void Test1() {
		 int Num1=400;
		System.out.println(Num1);
	}
	
	public void Test2() {
	 String Add= "Mabhale";
	 System.out.println(Add);  
	 	
		
		
	}
}
