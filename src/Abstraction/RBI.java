package Abstraction;

public abstract class RBI {

	public static void Loan() {     //non Abstract method
		 System.out.println("RBI Loan");
	 }
		public abstract void Creditcard();  //Abstract method
		
		public abstract void Debitcard();    //Abstract method
		
}
