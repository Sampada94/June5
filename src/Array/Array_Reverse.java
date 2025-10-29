package Array;

import java.util.Arrays;


public class Array_Reverse {

	public static void main(String[] args) {
		
		int rev[]= {8,9,4,6,7,2,5,12};
		
		System.out.println(rev.length);
		Arrays.sort(rev);
		
		for(int i=0;i<rev.length;i++) {
			System.out.print(rev[i]+" ");
		}

		System.out.println();
		
		for(int j=rev.length-1;j>=0;j--) {
			System.out.print(rev[j]+" ");
		}
		
		
		
	}

}
