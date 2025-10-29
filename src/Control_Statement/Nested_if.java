package Control_Statement;

public class Nested_if {

	public static void main(String[] args) {
		
		
		int X=100;
		int Y=200;
		int Z= 300;
		
		if( X>Y) {
			if( X>Z) {
				System.out.println("X is greater number");
			}
			
		}
		
		else if ( Y>Z) {
			System.out.println("Y is greater number");
		}
		else {
			System.out.println("Z is greater number");
		}
	}
}
