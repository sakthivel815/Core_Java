package innerclass;

class C{
	
	public void show() {
		System.out.println("In show..");
	}
	
	static class B{
		public void show1() {
			System.out.println("In show..");
		}
	}
}

public class Innerclass {

	public static void main(String args[]) {
		
		C obj=new C();
		obj.show();
		
		C.B obj1= new  C.B();
		obj1.show1();
		
		
		
	}
}
