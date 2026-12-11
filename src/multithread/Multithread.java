package multithread;

public class Multithread extends Thread {
	
	public void loop() {
		for(int i=0;i<10;i++) {
			try {
			System.out.println("Loop"+i);
			Thread.sleep(1000);
		}catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	}
	
	public void run() {
		for(int i=5;i<50;i++) {
			if(i%5==0) {
				System.out.println("Thread"+i);
			try {
			
			Thread.sleep(1000);
				
		}catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	}
	System.out.println("Thread completed");
}
}




