package multithread;

class A extends Thread{
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("In A");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class B extends Thread{
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("In B class");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}
public class Teluskomultithread {

	public static void main(String args[]) {
		
		A obj=new A();
		B obj1=new B();
		
//		obj.setPriority(Thread.MAX_PRIORITY);
//		System.out.println(obj1.getPriority());
		
		obj.start();
		try {
			Thread.sleep(20);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		obj1.start();
		
	}
}
