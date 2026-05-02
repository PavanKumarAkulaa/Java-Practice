package in.pavan.java.interfaceex;

public class MainRunEx {
	
	public static void main(String[] args) {
		
		Car car = new Car();
		car.startVehicle();
		
		Bus bus = new Bus();
		bus.startVehicle();
		bus.stopVehicle();
		
		Vehicle.cleanVehicle();
		
		
		
		  Vehicle vehicle = new Bus();
		  vehicle.stopVehicle();
		  vehicle.startVehicle();
		 
	}

}
