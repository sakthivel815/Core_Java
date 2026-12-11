package deadlock;

public class ClassA {
	synchronized void team1(ClassB classb) {
		System.out.println("thread class A");
		classb.normal2();
	}
	void normal1() {
		System.out.println("normal 1");
	}
}