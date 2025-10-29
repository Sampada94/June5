package Array;

public class Array_Multiple {

	public static void main(String[] args) {
		
		String row[]=new String[2];
		String column[][]=new String [2][3];
		
		column[0][0]="A";
		column[0][1]="B";
		column[0][2]="C";
		
		column[1][0]="D";
		column[1][1]="E";
		column[1][2]="F";
		
		
		System.out.print(column[0][0]+" ");
		System.out.print(column[0][1]+" ");
		System.out.println(column[0][2]);
		
		System.out.print(column[1][0]+" ");
		System.out.print(column[1][1]+" ");
		System.out.println(column[1][2]);
		
		System.out.println("  ");
		//by using for loop
		
		for(int i=0;i<row.length;i++) {
			for(int j=0;j<column[0].length;j++) {
				System.out.print(column[i][j]+" ");
				
			}
			System.out.println();
		}
	}
}
