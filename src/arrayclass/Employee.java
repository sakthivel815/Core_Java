package arrayclass;

import java.util.ArrayList;

public class Employee {

	private int age;
	private String name;
		
	public Employee(int age,String name) {
		this.age=age;
		this.name=name;
	}
	
	public int getage() {
		return age;
	}

	public void setage(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String args[]) {
		
		ArrayList<Employee> employee= new  ArrayList<>();
		
		employee.add(new Employee(32,"praveen"));
		employee.add(new Employee(25,"venkat"));
		employee.add(new Employee(31,"Doom"));
		
		employee.set(0, new Employee(24,"wanda"));
	
		for(Employee emp:employee) {
			
			System.out.println(emp.getage()+" "+emp.getName());
		
	}
}
}
