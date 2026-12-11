package multithread;

public class Anotherthread extends Parent implements Runnable {
	
	@Override
	public void run() {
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
	
	public void normalloop() {
		for(int i=0; i<40;i++) {
			if(i%5==0) {
				System.out.println("normal loop:"+i);
				
			}
		}
	}

}
