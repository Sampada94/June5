package Control_Statement;

public class if_else_if {

	public static void main(String[] args) {
		
		int marks=65;
		
		if(marks>=75) {
			System.out.println("First class");
		}
		else if(marks>=60) {
			System.out.println("Second class");
		}
		else if(marks>=35) {
			System.out.println("Passed");
		}
		else {
			System.out.println("Failed");
		}
	}
}
