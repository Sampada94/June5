package Practice;

public class Interface_main implements calculator,Casio {

	public static void main(String[] args) {
		 
		
		System.out.println("static or compile or early binding");
		Interface_main A1=new Interface_main();
		A1.Addition();
		A1.Substraction();
		A1.Multiplication();
		A1.Division();
		A1.Log();
		A1.Radian();
		
		System.out.println("***********************************************************************");
		System.out.println("Dyanamic or late binding");
		calculator A2=new Interface_main();
		A2.Addition();
		A2.Substraction();
		A2.Multiplication();
		A2.Division();
		
		System.out.println("***********************************************************************");
		System.out.println("Dyanamic binding");
		// parent class refvar=new child class
		Casio A3=new Interface_main();    
		A3.Log();
		A3.Radian();
		
	}

	@Override
	public void Log() {
		// TODO Auto-generated method stub
		System.out.println("Casio Log method");
	}

	@Override
	public void Radian() {
		// TODO Auto-generated method stub
		System.out.println("Casio Radian method");
	}

	@Override
	public void Substraction() {
		// TODO Auto-generated method stub
		System.out.println("Calculator Substraction method");
	}

	@Override
	public void Addition() {
		// TODO Auto-generated method stub
		System.out.println("Calculator Addition method");
	}

	@Override
	public void Multiplication() {
		// TODO Auto-generated method stub
		System.out.println("Calculator Multiplication method");
	}

	@Override
	public void Division() {
		// TODO Auto-generated method stub
		System.out.println("Calculator Division method");
	}

}
