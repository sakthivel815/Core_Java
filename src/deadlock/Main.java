package deadlock;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassA t1= new ClassA();
		ClassB t2= new ClassB();
		
		// deadlock
		Thread thread1= new Thread(()->{
			t1.team1(t2); // => class a ,b
		});
		thread1.start();
		Thread thread2= new Thread(()->{
			t2.team2(t1);
		});
		thread2.start();

	}

}