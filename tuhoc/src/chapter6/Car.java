package chapter6;

public class Car extends Vehicle {
	private String modelName="Ford";
	public Car() {
		
	}
	public static void main(String[] args) {
		
		Car car1=new Car();
		System.out.println(car1.brand);
		car1.hongk();
		
	System.out.println(car1.modelName);
	}

}
