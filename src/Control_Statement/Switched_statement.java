package Control_Statement;

public class Switched_statement {

	public static void main(String[] args) {
		
		int A=50;
		switch(A) {
		
		case 10:
			System.out.println("Matched with 10");
			break;
			
		case 20:
			System.out.println("Matched with 20");
			break;
			
		case 50:
			System.out.println("Matched with 50");
			break;
			
		case 100:
			System.out.println("Matched with 100");
			break;
			
			default:
				System.out.println("Not Matched");
		
		}
	}
}
