package Practice;

public  abstract class Abstract_superclass {

	public static void main(String[] args) {
	
		Abstract_subclass A1=new Abstract_subclass();
		A1.Creditcard();
		A1.Debitcard();
		A1.Loan();
		
	}
public static void Loan() {
	System.out.println("RBI Loan");
}
public abstract void Creditcard();

public abstract void Debitcard();

}
