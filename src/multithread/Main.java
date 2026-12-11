package multithread;

public class Main {

	public static void main(String args[]) {
		
		Multithread multithread= new Multithread();
		multithread.start();
		multithread.loop();
		System.out.println("thank you");
		System.out.println("---------------------------");
		Anotherthread anotherthread= new Anotherthread();
		Thread thread=new Thread(anotherthread);
		thread.start();
		anotherthread.evenno();
		anotherthread.normalloop();
	}
}
