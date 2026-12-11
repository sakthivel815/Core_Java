package abstractmethod;

abstract class Car{
	
	public abstract  void music();
	public abstract  void fly();
	public abstract  void race();
	
	public void drive() {
		System.out.println("Driving");
	}
	
	
}

abstract class Wagnor extends Car{
	public void music() {
		System.out.println("Driving");
	}
	public  void fly() {
		System.out.println("Flying...");
	}
}

class UpdatedWagnor extends Wagnor{			//concrete class
	
	public void race() {
		System.out.println("Racing..");
	}
}

public class Main {

	 public static void main(String[] args) {
		 Car car =new UpdatedWagnor();
		 car.drive();
		 car.music();
		 car.fly();
		 
	 }
}
