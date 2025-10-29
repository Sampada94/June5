package Practice;

public class Array13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

int arr[]= { 45,85,79,25,31,46,52,100};
		System.out.println(arr.length);
		int min1=arr[0];  //
		int min2=arr[0];  //
		
		for(int i=0;i<arr.length;i++) {  //45 85  79 25 31 46 52 100
			
			if(arr[i]<min1) {  // 
			min2=min1;   // 
			min1=arr[i];  // 
				
			}
			else if (arr[i]<min2 && arr[i]!=min1) {  
				min2=arr[i];  // 
			}
	}

		System.out.println(min2);
	}
}
