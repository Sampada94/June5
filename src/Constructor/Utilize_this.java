package Constructor;

public class Utilize_this {

	//declaration 
	String Product;
	String company;
	String Packagedate;
	String Expdate;
	
	
	
	public Utilize_this(String Product,String company,String Packagedate,String Expdate) {
		
		// initialization
		this.Product=Product;
		this.company=company;
		this.Packagedate=Packagedate;
		this.Expdate=Expdate;
		
	}
	public static void main(String[] args) {
	
		Utilize_this S1=new Utilize_this("kurkure","Balaji","17/07/2025","25/12/2026");
		
		System.out.println(S1.Product+" "+S1.company+" "+S1.Packagedate+" "+S1.Expdate);

		
	}

}
