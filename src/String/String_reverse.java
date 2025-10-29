package String;

public class String_reverse {

	public static void main(String[] args) {
		
		String S="Sampada dattaram Ghadashi";
		System.out.println(S.length());
		// reverse string by split method
		
		String S1[]=S.split("");
		for(int i=S1.length-1;i>0;i--) {
			System.out.print(S1[i]);  //  ihsadahG marattad adapma
		}
		
		// reversw string 
		System.out.println();
		
		for(int j=S.length()-1;j>0;j--) {
			System.out.print(S.charAt(j)); // ihsadahG marattad adapma
		}
	}
}
