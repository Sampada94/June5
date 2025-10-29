package Array;

public class Array_Addition {

	public static void main(String[] args) {
		
		int arr[]= {4,5,6,7,8,12,14,21};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println(sum);
	}
}
