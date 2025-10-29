package Final_Finally_Finalised;

public class Finally {

	public static void main(String[] args) {
		
		Finally F=new Finally();
		F.Test();

	}
	public void Test() {
		int no=500;
		try {
			int A=no/0;          // exception occur 
			System.out.println("Try block");
		}
		catch(ArithmeticException e) {
			System.out.println("catched block");
		}
		finally {
			System.out.println("Completed");
		}
		
		
	}

}
