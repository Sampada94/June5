package Array;

public class Array_2nd_smallest {

	public static void main(String[] args) {
		
		int arr[]= {15,19,7,22,10};
		
		int min1=arr[0]; // 15  7  7 
		int min2=arr[0];  //15  15 15
		
		for(int i=0;i<arr.length;i++) {  //15  19 7 22 10
			if(arr[i]<min1) {  // 15><15=F  19<15=F 7<15=T  22<7=F  10<7=F
				min2=min1;  // 15  7
				min1=arr[i];  // 15  7 7 7
				
			}
			 else if(arr[i]<min2 && arr[i]!=min1) {   //15<15=F 19<15=F  22<15=F  10<15=T
				 min2=arr[i];  //15 10
			 }
		}

		System.out.println(min2); //10
	}

}
