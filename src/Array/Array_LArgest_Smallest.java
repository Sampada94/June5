package Array;

public class Array_LArgest_Smallest {

	public static void main(String[] args) {
		

		int arr[]= {58,69,45,12,80};
		int max=arr[0];
		int min =arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);
	}
}
