package Variable;

public class Local_Variabble {

	public static void main(String[]args) {
		
		// local variable declared inside the method
		// scope of local

//		int no=522;
//		System.out.println(no);
		Local_Variabble.Test1();
		
		Local_Variabble place=new Local_Variabble();
		place.Test2();
	
		
	}
	public static void Test1() {
	
		String Name="Sampada";
		System.out.println(Name);
	}
	
	public void Test2() {
		  String Add="Mabhale";
		System.out.println(Add);
	}
}
