package Constructor;

public class Utilize {

	// declaration
	String Name;
	int Age;
	int Mob;
	String Add;
	
	public Utilize(String name,int age,int mob,String add) {
		
		Name=name;
		Age=age;
		Mob=mob;
		Add=add; 
		
		
	}
	public static void main(String[] args) {
		
		Utilize A1=new Utilize("Sampada",31,93212488,"Mabhale");
		
		System.out.println(A1.Name+ " " +A1.Age+" "+A1.Mob+" "+A1.Add);


	}

}
