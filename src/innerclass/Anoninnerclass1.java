package innerclass;

abstract class A{
	public abstract void  run();
	public abstract void  config();
	
}

public class Anoninnerclass1 {

	public static void main(String args[]) {
	
		A obj=new A()
		
		{
			public void  run() {
				System.out.println("In run...");
			}
				
			public  void  config() {
				System.out.println("In config...");
			}
				
		};
	}
}
