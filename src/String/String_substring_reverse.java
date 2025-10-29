package String;

public class String_substring_reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String S="Sampada dattaram Ghadashi";
		
		String S1[]=S.split(" ");
		
		for(int i=S1.length-1;i>=0;i--) {
			System.out.print(S1[i]+" ");    // Ghadashi dattaram Sampada 
		}
	}

}
