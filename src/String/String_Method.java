package String;

public class String_Method {

	public static void main(String[] args) {
		System.out.println("charAt method");
		
		// 1 . charAt method -it return char value for specified index
	//             0123456
		String S1="Sampada";
		System.out.println(S1.charAt(3));  // p
		
		System.out.println();
		System.out.println("length");
		
		// 2. length- It return lenght or size of string 
		String S2="Sampada";
		System.out.println(S2.length()); // 7
	    
		
		System.out.println();
		System.out.println("equals method");
		
		// 3. .equals method - it check equality of string with given object
		System.out.println(S1.equals(S2));  // true
		String S3="Java";
		System.out.println(S3.equals(S1));  //False
		
		System.out.println();
		System.out.println("isEmpty method");
		
		
		
		// 4. isEmpty method - to check string is empty or not 
		
		String S4="";
		System.out.println(S4.isEmpty());   // True
		System.out.println(S2.isEmpty());   // False
		
		System.out.println();
		System.out.println("replace method");
		
		// 5. replace= replace the char 
		System.out.println(S1.replace('a','X'));
		String S5="26-07-2025";
		System.out.println(S5.replace('-', '/'));
		
		System.out.println();
		System.out.println("replaceAll method");
		
		// 6.   replaceAll method
		String S6="Java";
		System.out.println(S6.replaceAll("Java", "Automation"));
		
		
		System.out.println();
		System.out.println("Substring method");
		
		//7 .Substring method - it return substring from given string 
//		           012345678910111213
		String S7="Velocity class";
		System.out.println(S7.substring(4,8));   // (4,7) =city  but taking ending index will be +1 index ie (4,8) 
		System.out.println(S7.substring(0,4));  // Velo
		System.out.println(S7.substring(11,14));  // ass
		System.out.println(S7.substring(10));  //lass
		
		
		System.out.println();
		System.out.println("indexOf method");
		
		// 8. indexOf method  - to find the index of character
		
		System.out.println(S7.indexOf('l'));  //2
		System.out.println(S7.indexOf('c'));  // 4
		System.out.println(S7.indexOf('c',S7.indexOf('c')+1));  // 9
		

		System.out.println();
		System.out.println("lastIndexOf method");
		
		// 9.lastIndexOf method- to find out last index of string 
		
		System.out.println(S7.lastIndexOf('s'));
		
		System.out.println();
		System.out.println("toLowerCase method");
		
		// 10. To lower case
		String S8="SAMPADA";
		System.out.println(S8.toLowerCase());
		
		
		System.out.println();
		System.out.println("toUpperCase method");
		
		// 11. To Upper case
		String S9="sampada";
		System.out.println(S9.toUpperCase());
		
		
		System.out.println();
		System.out.println("Trim method");
		
		//12 . Trim- remove starting and ending space
		String S10="     Sampada ";
		System.out.println(S10);
		System.out.println(S10.trim());
		
		
		System.out.println();
		System.out.println("Split method");
		
		//13.Split -return type of split is array ,String 
		
		String S11="Hello/world/Test/Java";
		String S12[]=S11.split("/");
		
		for(int i=0;i<S12.length;i++) {
			System.out.println(S12[i]);
		}
		System.out.println();
		 String S13="26-07-2025";
		 String S14[]=S13.split("-");
		 for(int j=0;j<S14.length;j++) {
			 System.out.println(S14[j]);
		 }
		 
		 
		 System.out.println();
			System.out.println("Concat method");
			
			//14.Concat method
			
			String A="Sampada";
			String B="Dattaram";
			String C="Ghadashi";
			
			System.out.println(A+" "+B+" "+C);
			
		
	}
}
