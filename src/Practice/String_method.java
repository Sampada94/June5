package Practice;

public class String_method {

	public static void main(String[] args) {
		 //        0123456
		String S1="Sampada";
		String S2="Automation";
		String S3="";
		String S4="Selenium";
		String S5="AKSHAY";
		String S6="  Akshay";
		
		
		//1.CharAt method
		System.out.println(S2.charAt(8));  //o
		
		//2 . lenght
		System.out.println(S1.length()); //7
		
		//3..equal
		System.out.println(S1.equals(S2));  // false
		
		// 4. isEmpty
		System.out.println(S3.isEmpty());  // true
		
		//5.replace
		System.out.println(S2.replace('u', 'x'));  // Axtomation
		
		//6. replaceAll
		System.out.println(S2.replaceAll("Automation","Java"));  // Java
		
		// 7 . substring 
		System.out.println(S4.substring(2,8));  // lenium
		 
		//8 indexOf
		System.out.println(S1.indexOf('d'));  //5
		System.out.println(S1.indexOf('a',S1.indexOf('a')+1));  //4
		System.out.println(S1.indexOf('a',S1.indexOf('a',S1.indexOf('a')+1)+1));  //6
		
		//9.lastIndexOf
		System.out.println(S4.lastIndexOf('m'));  //7
		
		//10. toUpperCase
		System.out.println(S1.toUpperCase());
		
		//11 toLowerCase
		System.out.println(S5.toLowerCase());
		
		//12.trim
		System.out.println(S6.trim());
		
		//13  Split
		
		String S7="Java/selenium/python/OOPS";
		String S8[]=S7.split("/");
		for(int i=0;i<S8.length;i++) {
		System.out.println(S8[i]);	
		}
		
		
		//14 concat
		System.out.println(S1+" "+S2);
		
		
		
		
		
	}
}
