package exception;

public class Exception1 {

	public static void main(String[] args) {
		
		int i=4;
		int j=0;
		
		int[] num=new int[5];
		try {
			j=18/i;
			System.out.println(num[5]);
		}
		catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("cannot didvided by zero");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("The limit excesses");
		}
		
		System.out.println(j);
		System.out.println("hello");
	}
}
