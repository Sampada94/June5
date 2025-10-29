package Practice;

public class Array6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[ ]= { 23,45,16,2,67,90};
		int min =arr[0];  //23  16  2
		for(int i=0;i<arr.length;i++) {  // 23-F  45  16 2  67 90
			if(min>arr[i]) {   // 23>45 -f   23>16 -t  16>2-T  2>67=F  2>90-F
				min=arr[i];  // 16  2
				
			}
		}
			
		System.out.println(min); // 2
		
		
		
	}

}
