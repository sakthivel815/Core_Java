package interfaces;

interface A{
	void dhoni();
	void rohit();
	
}

interface B {
	void bumrah();
	
}
class C implements A,B{
	public void dhoni() {
		System.out.println("Helicopter");
	}
	
	public void rohit() {
		System.out.println("pull shot");
	}
	public void bumrah() {
		System.out.println("bowled");
	}
	
}



public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A obj=new C();
		obj.dhoni();
		obj.rohit();
		
		B obj1=new C();
		obj1.bumrah();
		
	}

}
