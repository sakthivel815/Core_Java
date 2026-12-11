package innerclass;

class B{
	
	public void show() {
		System.out.println("In show..");
	}
}

//class A extends B{
//	public void show() {
//		System.out.println("In show..");
//	}
	
public class Anonymousinnerclass {

	public static void main(String args[]) {
		
		B obj=new B()
		{
			public void show() {
				System.out.println("In new show..");
			}
				};
		obj.show();
		
		
	}
}