package Constructor;

public class Constructor1 {

	static String Add="Mabhale";
	
	public Constructor1() {
		String name="Sampada";
		System.out.println(name);
		System.out.println(Add);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Constructor1 obj =new Constructor1();
		Constructor1 obj1 =new Constructor1();
		Constructor1 obj2 =new Constructor1();
		
		Constructor1.Test1();    // 100
	//	obj.Test1();               //100
		
		obj1.Test2(1,2);        // two argument constructor
		
		obj2.Demo(1,2,3);        //Three argument constructor
		
	}
	public static void Test1() {
		int A=100;
		System.out.println(A);
		
	}
	public static  void Test2(int b,int c) {
		System.out.println("two argument constructor");
	}

	public void Demo(int x,int y,int z) {
		System.out.println("Three argument constructor");
	}
}
