package Practice;

public class String_Reverse {

	public static void main(String[] args) {
		
		String S="Hello World";
		String A="Hello World";
		String B="Hello World";
		
		// 1. o/p= dlroW olleH
		
		for(int i=S.length()-1;i>=0;i--) {
			System.out.print(S.charAt(i));  // dlroW olleH
		}
		System.out.println();
		// by split method o/p=dlroW olleH
		
		String S1[]=S.split("");
		for(int j=S1.length-1;j>=0;j--) {
			System.out.print(S1[j]);  //dlroW olleH
		}
		System.out.println();
		
		// 2. o/p = World Hello
		String A1[]=A.split(" ");
		for(int k=A1.length-1;k>=0;k--) {
			System.out.print(A1[k]+" ");  //World Hello
		}
		
		
		System.out.println();
		//3.o/p = olleHdlroW
		
		String B1[]=B.split(" ");
		for(int x=0;x<B1.length;x++) {
			String B2=B1[x];
			for(int y=B2.length()-1;y>=0;y--) {
				System.out.print(B2.charAt(y));
			}
		}
		System.out.println();
		
		// 4. by strigBuffer  
		//    op=dlroW olleH
		
		StringBuffer SB=new StringBuffer("Hello World");
		System.out.println(SB.reverse());
	}
}
