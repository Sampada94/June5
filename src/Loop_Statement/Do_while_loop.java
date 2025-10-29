package Loop_Statement;

public class Do_while_loop {

	public static void main(String[] args) {
		
		// Syntax
		
		// Initialization
		// do{
		// printing statement 
		//increment/decrement  - if this is not mention then it will be infinite 
		//}
		// while(condition);
		
		int i=0;
		do {
			System.out.println(i);
			i++;  // if this is not mention then it will be infinite
		}
		while(i<=5);
		

		// WAP 10 to 1 nos
		int j=10;
		do {
			System.out.println(j);
			j--;
		}
		while(j>0);
		
		System.out.println("Next");
		
		// WAP even no from 1 to 30 
		
		int k=1;
		do {System.out.print(k+" ");
		k=k+2;
		}
		while(k<=30);
		
		
		System.out.println();
		
		// WAP odd no from 1 to 30
		int x=2;
		do {System.out.print(x+" ");
		x=x+2;
		}
		while(x<=30);
	}

}
