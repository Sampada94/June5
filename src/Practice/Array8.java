package Practice;

public class Array8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Object obj[]=new Object[5];
		
		obj[0]=6;
		obj[1]="Sam";
		obj[2]=56.9f;
		obj[3]=true;
		obj[4]='A';
		
		System.out.println(obj.length);
		System.out.println("**************************");
		for(int i=0;i<obj.length;i++) {
			System.out.println(obj[i]);
		}
		
		
		
		
		}

}
