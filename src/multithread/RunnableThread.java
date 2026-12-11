package multithread;

//class C implements Runnable{
//	public void run() {
//		for(int i=0;i<=10;i++) {
//			System.out.println("In A");
//			try {
//				Thread.sleep(10);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//	}
//}
//
//class D implements Runnable{
//	public void run() {
//		for(int i=0;i<=10;i++) {
//			System.out.println("In B class");
//			try {
//				Thread.sleep(10);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//	}
//	
//}
public class RunnableThread {

	public static void main(String args[]) {
	
		
		Runnable obj=() ->
				{
				for(int i=0;i<=10;i++) {
					System.out.println("In A");
					try {
						Thread.sleep(10);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			};
		
		Runnable obj1=()-> 
				{
				for(int i=0;i<=10;i++) {
					System.out.println("In B");
					try {
						Thread.sleep(10);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				};
		
		Thread t1=new Thread(obj);
		Thread t2=new Thread(obj1);
		
//		obj.setPriority(Thread.MAX_PRIORITY);
//		System.out.println(obj1.getPriority());
		
		t1.start();
		
		t2.start();
		
	}
}
