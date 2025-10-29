package Array;

public class Array_Nonsimilar {

	public static void main(String[] args) {
		
		// when differnt datat type value we have to mentain then use Object
		
		Object obj[]=new Object[6];
		
		obj[0]=50;
		obj[1]="Sampada";
		obj[2]='A';
		obj[3]=21.21f;
		obj[4]=98989898;
		obj[5]=true;
		
		for(int i=0;i<obj.length;i++) {
			System.out.println(obj[i]);
		}
		
	}
}
