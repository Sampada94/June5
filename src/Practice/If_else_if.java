package Practice;

public class If_else_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int Marks=55;
		
		if(Marks>=90) {
			System.out.println("Outstanding");
		}
		else if(Marks>=75) {
			System.out.println("First class");
		}
		else if(Marks>=60) {
			System.out.println("Second class");
		}
		else if (Marks>=35) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Failed");
		}
	}

}
