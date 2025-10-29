package Inheritance;

public class hirarchical_father {

	public static void main(String[] args) {
		
		hirarchical_father.Car();
		
		
		hirarchical_father S=new hirarchical_father();
		S.Home();
		S.Land();
		
		 System.out.println("  ");
		                                                                                                                                        
		Hirarchical_son1 S1 =new Hirarchical_son1();
		S1.Bike();
		S1.Home();
		S1.Land();
	//	S1.Car();
		Hirarchical_son1.Car();
		
		 System.out.println("  ");
		 
		 
		Hirarchical_son2 S2 =new Hirarchical_son2();
		S2.Flat();
		S2.Home();
		S2.Land();
		
		 System.out.println("  ");
		 
		 
		Hirarchical_son3 S3 =new Hirarchical_son3();
		S3.Laptop();
		S3.Home();
		S3.Land();

		
	}
	public  void Home() {
		System.out.println("Home-2 BHk");
	}
	public  void Land() {
		System.out.println("Land-5 Acer");
	}
	public static void Car() {
		System.out.println("Car-Baleno");
	}
	

}
