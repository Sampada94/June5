package Method;

public class Nonstatic_method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Nonstatic_method RefV=new Nonstatic_method();
		RefV.Demo();
		
		Diff_nonstatic_Method RefV2=new Diff_nonstatic_Method();
		RefV2.Demo();
	}
	
	public void Demo() {
		String Name="Akshay";
		System.out.println(Name);
	}

}
