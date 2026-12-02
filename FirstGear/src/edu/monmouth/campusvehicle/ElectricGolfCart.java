package edu.monmouth.campusvehicle;

public class ElectricGolfCart  extends CampusVehicle {
	
	private int batteryLevel;
 
	public ElectricGolfCart(int batteryLevel, String id,
            String location, boolean available, Color color) {

        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    // Accessor
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Mutator
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    // Override checkout method
    @Override
    public void checkOut() {

        if (isAvailable() && batteryLevel > 20) {
            setAvailable(false);
        }
    }

    // Override toString method
    @Override
    public String toString() {

        return super.toString() +
                "\nBattery Level: " + batteryLevel + "%";
    }

}