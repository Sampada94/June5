package Keywords;

public class Superchild extends Superparent {

	public static void main(String[] args) {
		Superchild obj=new Superchild();
		obj.Test();
		
	//	System.out.println(super.Number);

//Super keyword used to access global variable from different class or super class
	}
	public void Test() {
		System.out.println(super.no);
		System.out.println(super.name);
	}

}
