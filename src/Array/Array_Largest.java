package Array;

import java.util.Arrays;

public class Array_Largest {

	public static void main(String[] args) {
		
		int arr[]= {23,34,45,56,54,22,43};
		 
		int max=arr[0]; // 23 ,34 45 56 56 56 
		
		for(int i=1;i<arr.length;i++) { // 34 45 56 54  22  43
			if(arr[i]>max) { // 34>23  45>34 56>45 54>56 -F  22>56 -F 43>56 -F
				max=arr[i]; //34  45  56 56 56  56
			}
			
		}

		System.out.println(max);
		
	}
}
