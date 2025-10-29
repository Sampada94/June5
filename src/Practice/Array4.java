package Practice;

public class Array4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr [ ]= {40,80,10,10,80,100 };
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[j]);
				}
			}
		}
		
		
		
		
		
	}

}
