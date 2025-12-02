package coreJava_Task_02_Hometask_Basics;

interface Vehicle {
	public void start();

	public void stop();

	public void service();

}

class Car implements Vehicle {
	private String model;
	private int loadCapacity;
	private int numberOfWheels;

	public Car(String model, int loadCapacity, int numberOfWheels) {
		super();
		this.model = model;
		this.loadCapacity = loadCapacity;
		this.numberOfWheels = numberOfWheels;
	}

	@Override
	public void start() {
		System.out.println("car is starting :" + model);

	}

	@Override
	public void stop() {

		System.out.println("car is stopping :" + model);
	}

	@Override
	public void service() {
		System.out.println("car serviced :" + model);

	}

	public void getLoadCapacity() {
		System.out.println("LoadCapacity of : " + model + " is " + loadCapacity);
	}

	public void getNumberOfWheels() {
		System.out.println("Wheels in the : " + model + " is " + numberOfWheels);
	}

}

class Truck implements Vehicle {
	private String model;
	private int loadCapacity;
	private int numberOfWheels;

	public Truck(String model, int loadCapacity, int numberOfWheels) {
		super();
		this.model = model;
		this.loadCapacity = loadCapacity;
		this.numberOfWheels = numberOfWheels;
	}

	@Override
	public void start() {
		System.out.println("Truck is starting :" + model);

	}

	@Override
	public void stop() {
		System.out.println("Truck stopped :" + model);

	}

	@Override
	public void service() {
		System.out.println("Truck serviced :" + model);

	}

	public void getLoadCapacity() {
		System.out.println("LoadCapacity of : " + model + " is " + loadCapacity);
	}

	public void getNumberOfWheels() {
		System.out.println("Wheels in the : " + model + " is " + numberOfWheels);
	}

}

class Motorcycle implements Vehicle {
	private String model;
	private int loadCapacity;
	private int numberOfWheels;

	public Motorcycle(String model, int loadCapacity, int numberOfWheels) {
		super();
		this.model = model;
		this.loadCapacity = loadCapacity;
		this.numberOfWheels = numberOfWheels;
	}

	@Override
	public void start() {
		System.out.println("Motorcycle is starting :" + model);

	}

	@Override
	public void stop() {
		System.out.println("Motorcycle stopped :" + model);

	}

	@Override
	public void service() {
		System.out.println("Motorcycle serviced :" + model);

	}

	public void getLoadCapacity() {
		System.out.println("LoadCapacity of : " + model + " is " + loadCapacity);
	}

	public void getNumberOfWheels() {
		System.out.println("Wheels in the : " + model + " is " + numberOfWheels);
	}

}

public class VehicleDealerShip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle car = new Car("BMW", 10, 4);
		Vehicle truck = new Truck("Tractor", 20, 7);
		Vehicle motorcycle = new Motorcycle("ByCycle", 2, 1);

		car.start();
		car.service();
		truck.service();
		motorcycle.stop();
		((Car) car).getLoadCapacity();
		((Car) car).getNumberOfWheels();
		((Truck) truck).getLoadCapacity();
		((Truck) truck).getNumberOfWheels();
		((Motorcycle) motorcycle).getLoadCapacity();
		((Motorcycle) motorcycle).getNumberOfWheels();
	}

}
