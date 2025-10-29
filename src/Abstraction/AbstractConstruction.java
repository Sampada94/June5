package Abstraction;

public abstract class AbstractConstruction {

	public AbstractConstruction() {
		
		this(100);
	//this(500,600);  // at time one this keyword used
	}
	
	public AbstractConstruction(int i) {
		System.out.println("One input Parameter constructor :"+i);
	}
	public AbstractConstruction(int A,int B) {
		System.out.println(A+" "+B);
	}

}
