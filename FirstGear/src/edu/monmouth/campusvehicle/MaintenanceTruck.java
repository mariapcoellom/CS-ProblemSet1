package edu.monmouth.campusvehicle;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MaintenanceTruck extends CampusVehicle {
	private LocalDate lastCheckUp;

    // Constructor
    public MaintenanceTruck(LocalDate lastCheckUp, String id,
            String location, boolean available, Color color)
            throws CampusVehicleException {
    	
        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    // Accessor==
    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }

    // Mutator
    public void setLastCheckUp(LocalDate lastCheckUp) throws CampusVehicleException {
    	
    	if (lastCheckUp == null) {
    		throw new CampusVehicleException("Last checkup data cannot be null.");
    	}
    	if (lastCheckUp.isAfter(LocalDate.now())) {
    		throw new CampusVehicleException("Last checkup data cannot be in the future.");
    	}
        this.lastCheckUp = lastCheckUp;
    }

    // Override checkout method
    @Override
    public void checkOut() throws CampusVehicleException {

        long days = ChronoUnit.DAYS.between(
                lastCheckUp, LocalDate.now());

        if (!isAvailable()) {
        	throw new CampusVehicleException("Maintenance truck is not available.");
        }
        if (days < 0 || days >= 10) {
        	throw new CampusVehicleException("Maintenance truck requires a checkup.");
        }
            setAvailable(false);

    }

    // Override toString method
    @Override
    public String toString() {

        return super.toString() +
                "\nLast Checkup: " + lastCheckUp;
    }
}

