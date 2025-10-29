package Array;

public class Array_Duplicate {

	public static void main(String[] args) {
		
		int arr[]=	{45,5,45,56,78,4};
		System.out.println(arr.length); //6
		
		for(int i=0;i<arr.length;i++) {
			for (int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[j]+" ");
				}
			}
		}
		
		
		
		}
}
