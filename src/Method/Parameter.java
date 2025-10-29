package Method;

public class Parameter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// static method
		//direct calling == methodname(value1 ,value2);	
		Add(25,25); 
		
		
		//calling by class == classname.methodname(value1,value2);
		
		Parameter.Add(50,50 );
		
		
		//nonstatic method
		Parameter Var1=new Parameter();
		Var1.Sub(90, 40);
	}
	public static void Add(int a,int b) {
		int c=a+b;
		System.out.println(c);		
				
	}
	public void Sub(int X,int Y) {
		
		int Z=X-Y;
		System.out.println(Y);
	}

}
