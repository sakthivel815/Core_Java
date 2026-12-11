package collections;

import java.util.concurrent.*;
//import java.util.concurrent.LinkedBlockingDeque;

public class Dequedynamic {

	public void blockdeque() {
		BlockingDeque<Integer> data=new LinkedBlockingDeque<>(3);
		
		data.add(20);
		data.add(30);
		data.add(10);
//		data.offerfirst(3);
		data.offer(40);
		
		
		System.out.println(data);
	} 
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Dequedynamic deque=new  Dequedynamic();
		 deque.blockdeque();
	}

}
