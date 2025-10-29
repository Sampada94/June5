package Interface;

public class AdvanceCalculator implements Calculator ,Casio{

	
	
	public static void main(String[] args) {
	//	Calculator C1=new Calculator();
	//	Casio C2 =new Casio();
		//this type of initialization not applicable
		
		
		AdvanceCalculator A=new AdvanceCalculator();
		A.Log();
		A.Rad();
		A.Addition();
		A.Substraction();
		A.Multiplication();
		A.Divide();
		
		System.out.println(" ");
		
		
		Calculator C1=new AdvanceCalculator();
		C1.Addition();
		C1.Substraction();
		C1.Multiplication();
		C1.Divide();
		
		System.out.println(" ");
		
		Casio C2=new AdvanceCalculator();
		C2.Log();
		C2.Rad();
		
		
	}

	@Override
	public void Log() {
		System.out.println("Casio Log");
		
	}

	@Override
	public void Rad() {
		System.out.println("Casio Rad");
		
	}

	@Override
	public void Addition() {
		System.out.println("Calculator Addition");
		
	}

	@Override
	public void Substraction() {
		System.out.println("Calculator Substraction");
		
	}

	@Override
	public void Multiplication() {
		System.out.println("Calculator Multiplication");
		
	}

	@Override
	public void Divide() {
		System.out.println("Calculator Divide");
		
	}

}
