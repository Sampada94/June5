package Method;

public class Static_method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//direct calling 
		Demo();
		
		// calling by class
		Static_method.Demo();
		
		Diff_static_method.Test();
		
	}
	public static void Demo() {
		
		int A=100;
		System.out.println(A);
	}

}
