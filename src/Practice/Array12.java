package Practice;

public class Array12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= { 5,2,8,9,5,4,8};
		
		int max1=arr[0];  //5  8  9
		int max2=arr[0];  //5  5  8
		
		for(int i=0;i<arr.length;i++) {  //5 2 8 9 5 4 8
			if(arr[i]>max1) {  // (5>5 = F) (2>5=F)(8>5=T)(9>8=T) (5>9=F) (4>9=F) (8>9=F)
				max2=max1;  // 5 8 
				max1=arr[i];  // 8  9
			}
			else if(arr[i]>max2 && arr[i]!=max1) {   // (5>5=F) (2>5=F) (5>8=F)(4>8=F) (8>8=F&&8!=0=F)
				max2=arr[i];
			}
		}
		System.out.println(max2); //8
		
	}

}
