package Array;

public class Array_Matrix {

	public static void main(String[] args) {
		 //           0 1 2   0 1 2   0 1  2   0  1   2
		int no[][]= {{2,3,4},{5,6,7},{8,9,10},{11,12,13}};
		         //     0       1        2        3
		System.out.println(no.length); // row's length  - 4 ie no of bracket
		System.out.println(no[0].length); // column's length  - 3 ie no of element present in each  bracket
		System.out.println(no[2][2]);    // 10
		
		for(int i=0;i<no.length;i++) {     // iterate thr row   i=0 row ,i=1 row
			for(int j=0;j<no[i].length;j++) {   // iterate thr colomns in the current row  2
				System.out.print(no[i][j]+" ");  //[0,0]=2 ,[0,1]=3 ,[0,2]=4  ,[1,0]=5
				
			}
			System.out.println(); // move to the next line of row
		}
		

	}

}
