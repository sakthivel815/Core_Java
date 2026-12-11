package oops;

class A{
	
	public A() {
		super();
		System.out.println("In A");
	}
	
	public A(int n) {
		super();
		System.out.println("Int A int");
	}
	
}
class B extends A{
	public B() {
		super(5);
		System.out.println("In B");
	}
	
	
	public B(int n) {
		super();
		System.out.println("Int B int");
	}
}

public class This_super {
	
	public static void main(String[] args) {
		
		B b1=new B(5);
		
	}

}
