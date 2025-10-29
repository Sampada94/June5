package Practice;

public class Method_Overloading {

	public static void main(String[] args) {
		
		Method_Overloading ref=new Method_Overloading();
		ref.Demo();
		ref.Demo(100);
		ref.Demo(500,800);
		ref.Demo("Sampada",30,"Ratnagiri");		
	}
	public static void Demo() {
		System.out.println("zero argument ");
	}
	
	public  void Demo(int a) {
		System.out.println("one argument : "+a);
	}
	public  void Demo(int a,int b) {
		System.out.println("two argument : "+a+" "+b);
	}
	public static void Demo(String name,int age,String add) {
		System.out.println("Three argument : "+name+" "+age+" "+add);
		
	}
}
