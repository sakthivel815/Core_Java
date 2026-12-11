package staticvariable;

class Mobile{
	String brand;
	int price;
	static String name;
	
	static {
		System.out.println("Static Block");
	}
	public Mobile() {
		System.out.println("Constructor");
	}
	
	public void show() {
		System.out.println(brand+":"+price+":"+name);
	}
	
	public static void show1(Mobile m1) {
		System.out.println(m1.brand+":"+m1.price+":"+name);
		System.out.println("Hello world");
	}
}

public class Variables {

	public static void main(String args[]) throws ClassNotFoundException {
		
		Class.forName("Mobile");
		
		Mobile m1=new Mobile();
		m1.brand="apple";
		m1.price=100_000;
		Mobile.name="Android";
		
		Mobile m2=new Mobile();
		m2.brand="redmi";
		m2.price=50000;
		m2.name="smartphone";
		
		m1.name="dhoni";
		
		m1.show();
		m2.show();
		
		Mobile.show1(m1);

		
		
	}
}
