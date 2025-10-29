package Keywords;

public class This_Keyword {

	int A=100;
	
	
	// this keyword used to access global variable from same class 
	
	public static void main(String[] args) {
		
		
		This_Keyword obj =new This_Keyword();
		obj.Demo();
	
		
		
	}
	public  void Demo() {
		
		System.out.println(this.A);
	}

}
