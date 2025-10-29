package Practice;

public class Array11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// 2nd largest
		
		int arr[]= { 45,85,79,25,31,46,52,100};
		
		int max1=arr[0];  // 45 85  85  100
		int max2=arr[0];  //45  45  79   85
		
		for(int i=0;i<arr.length;i++) {  //45 85  79 25 31 46 52 100
			
			if(arr[i]>max1) {  // 45>45=F  85>45=T  79>85=F  25>85=F  31>85=F 46>85=F 52>85=F (100>85=T)
			max2=max1;   // max2=45  , 85
				max1=arr[i];  // 85  100
				
			}
			else if (arr[i]>max2 && arr[i]!=max1) {  // 45>45=F  ( 79>45=T 79!=85=T)  (25>79=F) (31>79=F) (46>79=F) (52>79=F)  
				max2=arr[i];  // 79
			}
		}
		System.out.println(max2);
	}

}
