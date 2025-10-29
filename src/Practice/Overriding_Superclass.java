package Practice;

public class Overriding_Superclass {

	public static void main(String[] args) {
		Overriding_Suberclass C1 =new Overriding_Suberclass();
		
		C1.start();    //Static method---Baleno start
		C1.stop();   // Nonstatic method---Car stop
		C1.Refill();   //Nonstatic method---Baleno Refill
		
		
		
		Overriding_Superclass C2=new Overriding_Suberclass();
		C2.start();   //Static method---Car start
		C2.stop();  //Nonstatic method---Car stop
		
		
	}
	public static void start() {
		System.out.println("Static method---Car start");
	}
	public  void stop() {
		System.out.println("Nonstatic method---Car stop");
	}
}
