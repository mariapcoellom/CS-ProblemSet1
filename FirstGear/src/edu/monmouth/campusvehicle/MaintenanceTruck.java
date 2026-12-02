package edu.monmouth.campusvehicle;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MaintenanceTruck extends CampusVehicle {
	private LocalDate lastCheckUp;

    // Constructor
    public MaintenanceTruck(LocalDate lastCheckUp, String id,
            String location, boolean available, Color color) {

        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    // Accessor
    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }

    // Mutator
    public void setLastCheckUp(LocalDate lastCheckUp) {
        this.lastCheckUp = lastCheckUp;
    }

    // Override checkout method
    @Override
    public void checkOut() {

        long days = ChronoUnit.DAYS.between(
                lastCheckUp, LocalDate.now());

        if (isAvailable() && days >= 0 && days < 10) {
            setAvailable(false);
        }
    }

    // Override toString method
    @Override
    public String toString() {

        return super.toString() +
                "\nLast Checkup: " + lastCheckUp;
    }
}

