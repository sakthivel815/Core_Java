package oops;

class Human{
	
	private int age;
	private String name;
	
	public Human() {
		age=12;
		name="velsamy";
		
	}
	
	public Human(int age,String name) {
		this.age=age;
		this.name=name;
		
	}
	
	public int getage() {
		return age;
	}
	
	public void setage(int age) {
		this.age=age;
//		System.out.println(age);
	}
	public String getname() {
		 return name;
	}
	
	public void setname(String name) {
		this.name=name;
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		
		Human h1=new Human();
		Human h2=new Human(10,"psa");
//		h1.setage(32);
//		h1.setname("sakthi");
		System.out.println(h1.getname()+ ":"+ h1.getage());
		System.out.println(h2.getname()+ ":"+ h2.getage());

//		System.out.println(h1.getage());
		
	}
}
