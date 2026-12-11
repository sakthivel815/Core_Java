package inheritance;

public class Main {
	
	public static void main(String args[]) {
		
//		Calc calc=new Calc();
		Advancecalc advance=new Advancecalc();
		System.out.println(advance.add(23, 21));
		
		
		Veryadvancecalc veryadvancecalc=new Veryadvancecalc();
		
		System.out.println(veryadvancecalc.add(23, 21));
		System.out.println(veryadvancecalc.sub(23, 21));
		System.out.println(veryadvancecalc.mul(4, 2));
		System.out.println(veryadvancecalc.div(4, 2));
		System.out.println(veryadvancecalc.modulo(4, 2));
		
//		System.out.println(advance.add(23, 21));
//		System.out.println(advance.sub(23, 21));
//		System.out.println(advance.mul(4, 2));
//		System.out.println(advance.div(4, 2));
	}
	
}

