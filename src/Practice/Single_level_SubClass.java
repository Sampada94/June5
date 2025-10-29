package Practice;

public class Single_level_SubClass extends Single_level_SuperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Single_level_SubClass S1=new Single_level_SubClass();
		S1.Car();
		S1.Home();
		S1.Mobile();
		S1.Laptop();
		
		System.out.println("   ");
		
		Single_level_SuperClass.Car();
		Single_level_SubClass.Laptop();
		
	}
	public void Mobile() {
		System.out.println("Son Mobile");
	}
public static void Laptop() {
	System.out.println("Son laptop");
}
}
