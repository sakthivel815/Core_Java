//package syn_thread;
//
//public class Task_synthread {
//	
//	synchronized void m1() {
//		for(int i=0;i<=5;i++) {
//			try {
//			System.out.println("M1:"+i);
//			Thread.sleep(1000);
//			
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//			try {
//				wait();
//				System.err.println("thread completed1");
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		
//	synchronized void m2() {
//		for(int i=0; i<=10;i++) {
//			
//			try {
//				System.out.println("M2:"+i);
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//		
//		try {
//			wait();
//			System.out.println("thread 3 completed");
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//	synchronized void m3() {
//		for(int i=11;i<=5;i++) {
//			try {
//				System.out.println("M3:"+i);
//				Thread.sleep(1000);
//			}
//		}
//	}
//		
//	}
//	public static void main(String args[]) {
//			
//			
//		}
//	}
//	
//
