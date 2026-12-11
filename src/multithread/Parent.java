package multithread;

public class Parent {
	
	public void evenno() {
		for(int i=0;i<10;i++) {
			if(i%2==0) {
				try {
					System.out.println("Evenno:"+i);
					Thread.sleep(1000);
				}catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
	}
}
