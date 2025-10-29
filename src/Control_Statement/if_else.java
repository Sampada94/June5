package Control_Statement;

public class if_else {

	public static void main(String[] args) {
		
		int A=50;
		int B=30;
		
		if(A<B) {
			System.out.println("A is less than B"); // statement 1  executed only if condition is true 
		}
		else {
			System.out.println("A is greater than B ");  // Statement 2  executed only if condition is false 
		}

		int No=50;
		if(No%2==0) {
			System.out.println("Number is even");
		}
		else {
			System.out.println("Number is odd");
		}
	}

}
