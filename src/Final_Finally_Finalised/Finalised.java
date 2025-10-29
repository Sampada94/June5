package Final_Finally_Finalised;

public class Finalised {

	public static void main(String[] args) {
		Finalised F=new Finalised();
		F.Demo();
//		F.finalize();  // not call lyk this way
		
		// to call finalized method 
		F=null;
		System.gc();
		
		

	}
	public void Demo() {
		System.out.println("Demo");
	}
	public void finalize() {
		System.out.println("finalize");
	}

}
