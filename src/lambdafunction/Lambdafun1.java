package lambdafunction;

interface B{
	int add(int i,int j);
}

public class Lambdafun1 {

	public static void main(String[] args) {
		B obj= (i, j)-> i+j;
		
		int result=obj.add(12,10);
		System.out.println(result);
		
}
}