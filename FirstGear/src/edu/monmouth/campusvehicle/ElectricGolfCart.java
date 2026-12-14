package edu.monmouth.campusvehicle;

public class ElectricGolfCart  extends CampusVehicle {
	
	private int batteryLevel;
 
	public ElectricGolfCart(int batteryLevel, String id,
            String location, boolean available, Color color)
			throws CampusVehicleException {

        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    // Accessor
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Mutator
    public void setBatteryLevel(int batteryLevel) throws CampusVehicleException {
    	
    	if (batteryLevel < 0 || batteryLevel > 100 ) {
    		throw new CampusVehicleException("Battery level must be between 0 and 100.");
    	}
    	
        this.batteryLevel = batteryLevel;
    }

    // Override checkout method
    @Override
    public void checkOut() throws CampusVehicleException {

        if (!isAvailable()) {
        	throw new CampusVehicleException("Golf cart is not available.");
        }
        if (batteryLevel <= 20) {
        	throw new CampusVehicleException("Insufficient Battery level.");
        }
        setAvailable(false);
    }

    // Override toString method
    @Override
    public String toString() {

        return super.toString() +
                "\nBattery Level: " + batteryLevel + "%";
    }

}