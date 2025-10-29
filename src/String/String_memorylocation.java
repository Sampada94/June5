package String;

public class String_memorylocation {

	public static void main(String[] args) {
		
		String S1=new String ("Sampada");
		String S2=new String("Akshay");
		String S6=new String("Sampada");
		
	 
		String S3="Sampada";
		String S4="Java";
		String S5="Sampada";
		
		// by using new keyword string memory location is in heap area 
		// by string lateral memory location is in SCP ie string constant poll
		// .equals check only content equality 
		// == check object is same or not 
		// int scp there will be only check content
		
		System.out.println(S1.equals(S6));  // true
	  //  System.out.println(S1==S6);	// false
	//	System.out.println(S1==S2);  // false
	//	System.out.println(S1.equals(S2));  // false
	//	System.out.println(S1==S3);  // false
	//	System.out.println(S1==S4);  // false
	//	System.out.println(S1==S5);  // false
	//	System.out.println(S1.equals(S2));  // false
	//	System.out.println(S1.equals(S3)); // True
	//	System.out.println(S3.equals(S5));  // true
	//	System.out.println(S3==S5); // true  - this is in scp so 
	//	System.out.println(S3==S4);  // false
	//	System.out.println(S3.equals(S4)); // false
		
	}
}
