package deadlock;

public class ClassB {

	synchronized void team2(ClassA classA) {
		System.out.println("thread class B");
		classA.normal1();
	}
	void normal2() {
		System.out.println("normal 2");
	}
}