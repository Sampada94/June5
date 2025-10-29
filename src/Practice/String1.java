package Practice;

public class String1 {

	public static void main(String[] args) {
		
		String S1="Sampada";
		String S2="Sampada";
		String S3="JAVA";
		String S4="      Sampada     ";
		
		
		
		System.out.println(S1.charAt(3));
		
		System.out.println(S1.length());
		
		System.out.println(S1.equals(S2));
		System.out.println(S1.equals(S3));

		System.out.println(S1.isEmpty());
		
		System.out.println(S1.replace('a', 'x'));
		
		System.out.println(S3.replaceAll("JAVA", "Automation"));
		
		System.out.println(S1.substring(3,7));
		
		System.out.println(S1.indexOf('a'));
		
		System.out.println(S1.indexOf('a',S1.indexOf('a')+1));
		
		System.out.println(S1.indexOf('a',S1.indexOf('a',S1.indexOf('a')+1)+1));
		
		System.out.println(S1.lastIndexOf('a'));
		
		System.out.println(S1.toUpperCase());
		
		System.out.println(S3.toLowerCase());
		
		System.out.println(S4);
		
		System.out.println(S4.trim());
		
		String S5="ABC/PQR/LMN/XYZ";
		String S6[]=S5.split("/");
		for(int i=0;i<S6.length;i++) {
			System.out.println(S6[i]);
			
			
			String S7="Velo";
			String S8="City";
			System.out.println(S7+S8);
		}
		
	}

}
