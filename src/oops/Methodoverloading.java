package oops;

import java.util.Scanner;

class Calculator{
	 
	public int add(int num1,int num2) {
		return num1+num2;	
}
	public int add(int num1,int num2,int num3) {
		return num1+num2;	
}
	public double add(double num1,int num2) {
		return num1+num2;	
}
}

public class Methodoverloading {
		Scanner sc= new Scanner(System.in);
		//same class method name will same => parameter(complied time)
	 void calculate(int a,int b) {
		 System.out.println("add:"+(a+b));
	 }
	 void calculate(double a,double b) {
		 System.out.println("sub:"+(a-b));
	 }
	 void calculate(double a,int b) {
		 System.out.println("div:"+a/b);
	 }
	 void calculate() {
		 System.out.println("value1");
		 int a=sc.nextInt();
		 System.out.println("value2");
		 int b=sc.nextInt();
		 System.out.println("muli:"+a*b);
		 
	 }
 
 public static void main(String[] args) {
	 Methodoverloading calculatoroverload=new Methodoverloading();
	 Calculator calculator=new Calculator();
	 int result=calculator.add(32, 45,32);
	 System.out.println(result);
	 
//			 calculatoroverload.calculate(30.80d, 40.70d);// object find=> overloading
//			 calculatoroverload.calculate(20, 10);
//			 calculatoroverload.calculate(40.700d,80);
//			 calculatoroverload.calculate();
 }
}
