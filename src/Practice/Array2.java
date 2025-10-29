package Practice;

public class Array2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int mat[][]= {{ 1,2,2},{4,5,8 },{7,4,2 } };
		
		System.out.println(mat.length);  // row size === no of bracket
		System.out.println(mat[0].length);  // col size === no of element present eact bracket
		
		
		
		
		
		for(int j=0;j<mat.length;j++) {
			for(int k=0;k<mat[0].length;k++){
				System.out.print(mat[j][k]+" ");
			}
			System.out.println();
		}
	}
	}


