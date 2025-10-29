package Abstraction;

public class HDFC extends RBI {

	public static void main(String[] args) {
		
		HDFC H=new HDFC();
		H.Debitcard();
		H.Creditcard();
		H.Fund();
		H.Loan();
		
		System.out.println("  ");
		
		RBI R=new HDFC();
		R.Debitcard();
		R.Creditcard();
		R.Loan();
		
		

	}
	public void Debitcard() {
		System.out.println("HDFC Debitcard");
	}
	public void Creditcard() {
		System.out.println("HDFC Creditcard");
	}
	public void Fund() {
		System.out.println("HDFC Fund");
	}
	public static void Loan() {
		System.out.println("HDFC Loan");
	}

}
