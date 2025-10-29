package Control_Statement;

public class nested_if_2 {

	public static void main(String[] args) {
		
		int Age=17;
		int weight =30;
		
		if(Age>=18) {
			if(weight>=40) {
				System.out.println("You are eligible for blood donation");
			}
		}
		else if (Age<=18) {
			System.out.println("Age is minimum as pr requirement");
		}
		else {
			System.out.println("Not eligible");
		}

		
		int a=25;
		int w=45;
		if((a>=18)&&(w>=40)) {
			System.out.println("You are eligible");
		}
		else {
			System.out.println("You are not eligible");
		}
	}

}
