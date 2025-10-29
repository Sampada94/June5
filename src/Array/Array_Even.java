package Array;

public class Array_Even {

	public static void main(String[] args) {
		
		int arr[]= {2,5,8,6,7,9,11,13,14};
		
		System.out.println("Even no");
		for(int i=0;i<arr.length;i++) {
				if(arr[i]%2==0) {
		      	System.out.println(arr[i]);
					
			}
		}
 
		System.out.println();
		System.out.println("Odd no");
		for(int j=0;j<arr.length;j++) {
				if(arr[j]%2!=0) {
		      	System.out.println(arr[j]);
					
			}
		}
		
	}
	}

