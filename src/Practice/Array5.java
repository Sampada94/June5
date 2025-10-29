package Practice;

public class Array5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {45,12,78,23,87,12 };
		
		int max=0;  //0 45  78  87
		
		for(int i=0;i<arr.length;i++) {  // 45 12 78 23 87 12
			if(arr[i]>max) {  // 45>0=T  12>45=F 78>45=T  23>78=F  87>78=T 12>87=F
				max=arr[i];  // 45 78 87
			}
			
		}
		System.out.println(max); // 87
		
		
		 
		
		
		
		}

}
