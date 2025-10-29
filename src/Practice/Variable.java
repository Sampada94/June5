package Practice;

public class Variable {

	static int No=500;
	String Name="Sampada";
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/* local variable
		1.  variable declared inside the method , block,constructor only
        2.  non static
       3.  there is no default value of local varible
       4.  Access modifier cant be used as local varible
        
        
        global variable
        
        1.variable declare oustside the method but inside the class
        2. there are two type of varible - 1. static global varible  2. non static global varible
        3. static global varible declare with static keyword out side the method
        4. non static global varible declare wo nonstatic keyword .
        5. they are permenant
        */
		
		int a=5;
		System.out.println(a);
		
		Variable.Test1();
		
		Variable obj =new Variable();
		obj.Test2();
		System.out.println(Variable.No);
		
		System.out.println(obj.Name);
		
		Diff_class obj1=new Diff_class();
		System.out.println(obj1.Add);
		
		obj1.Demo();
		
		System.out.println(Diff_class.Mob);
		
		System.out.println(Diff_class.sss);
		
		
		
	}
	public static void Test1() {
		int B=100;
		System.out.println(B);
		
	}
	public void Test2() {
		int C=200;
		System.out.println(C);
	}

}
