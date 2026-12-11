package lambdafunction;

@FunctionalInterface
interface A{
	void show(int i);
}

public class Lambdafunction {

	public static void main(String[] args) {
		
			A obj=(int i)->System.out.println("In show.."+i);
		obj.show(5);
		
		
		
//		A obj=new A()
//		
//		{
//			public void show() {
//				System.out.println("In show..");
//			}
//		};
//		obj.show();
	}
}
