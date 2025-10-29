package Practice;

public class Array_Matrix {

	public static void main(String[] args) {
		
		int arr[][]= {{11,12,13},{14,15,16},{17,18,19},{20,21,22},{25,28,30}};
		
		System.out.println(arr.length);
		System.out.println(arr[0].length);
		
		for(int i=0;i<arr.length;i++) {  
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
