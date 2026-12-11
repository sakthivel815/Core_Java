package oops;

import inheritance.Veryadvancecalc;
import inheritance.*;

//class Football{
//	
//	public void goal() {
//		System.out.println(" Goal");
//	}
//	
//	public void sixer() {
//		System.out.println("Sixer");
//	}
//}
//class Cricket extends Football{
//	public void goal() {
//		System.out.println("Boundry");
//	}
//	
//}

class Calc{
	
	public int add(int a,int b) {
		return a+b;
	}
	
	public int sub(int a,int b) {
		return a-b;
	}
}
class Advancecalc extends Calc{
	public int add(int a,int b) {
		return a+b+1;
	}
	
}


public class Methodoverriding {
	public static void main(String args[]) {
		
		
		Advancecalc advance=new Advancecalc();
		System.out.println(advance.add(2, 1));
		
        Veryadvancecalc veryadvancecalc=new Veryadvancecalc();
		
		System.out.println(veryadvancecalc.add(23, 21));
		System.out.println(veryadvancecalc.sub(23, 21));
		
		
//		Cricket cricket=new Cricket();
//		cricket.goal();
//		cricket.sixer();
//		
	}

}
