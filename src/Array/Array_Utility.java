package Array;

public class Array_Utility {

	public static void main(String[] args) {
		
		// Array declaration
		//syntax  :  datatype arrayname[]=new datatype[size of array];
	
		int arr[]=new int[5];
		
		// array initialization
		// arrayname[0]=10;
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;   
		
	//	arr[5]=50;
  // while writing prog there will be no any error but while running there will show excepetion array index out of bounds

		char letter[]=new char[5];
		letter[0]='A';
		letter[1]='B';
		letter[2]='C';
		letter[3]='D';
		letter[4]='E';
		
		//usages
		System.out.println(arr[3]);
		System.out.println(letter[4]);
		// finding length of array 
		// syntax ; System.out.println(arrayname.length);
		
		System.out.println(arr.length);
		System.out.println(letter.length);
		
		
		// writing all value in one time we used loop
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

		for(int j=0;j<letter.length;j++) {
			System.out.println(letter[j]);
		}
	
	}	

}
