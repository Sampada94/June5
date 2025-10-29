package Array;

public class Array_secondLargest {

	public static void main(String[] args) {
		
		int arr[]= {12,18,78,45,69,61};
		
		
	//	int Max1=Integer.MIN_VALUE;
		
	//	int Max2=Integer.MIN_VALUE;
		
//		Arrays.sort(arr);
		//	System.out.println(arr[arr.length-2]);  // occur time complexity is 0(logN)
			//this is not applicable when value are replace in array.
			
			// use this methos to find out 2nd largest no.
		
		int Max1=arr[0];   // 12 12 18  78 78 78
		int Max2=arr[0];   // 12 12 12  18 45 69
		
		for(int i=0;i<arr.length;i++) {  // 12 18 78 45 69 61
			if(arr[i]>Max1) {  // 12>12=F  18>12=T 78>18=T  45>78=F  69>78=F 61>78=F  (if this condion is false then we go for else if loop
				Max2=Max1;   // max2=12  max2=18 
				Max1=arr[i];  // 18 78  78
				
			}
			else if (arr[i]>Max2 && arr[i]!=Max1) {   // 12>12 =F  18>12=T  45>18=T  69>45=T  61>69=F
				Max2=arr[i]; // 18 45 69 
			
			}
			
		}
		System.out.println("second largest value : "+Max2);  //69
	}
	
}
