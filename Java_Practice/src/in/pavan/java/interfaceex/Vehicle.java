package in.pavan.java.interfaceex;

public interface Vehicle {
	
	void startVehicle();
	
	public default void stopVehicle() {
		System.out.println("Vehicle Stopped....");
	}
	
	public static void cleanVehicle() {
		System.out.println("Vehicle cleaned.....");
	}

}
