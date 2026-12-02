package edu.monmouth.problemset5;

import java.time.LocalDate;

import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.ElectricGolfCart;
import edu.monmouth.campusvehicle.MaintenanceTruck;
import edu.monmouth.campusvehicle.Color;

	public class ProblemSet5 {

	    public static void main(String[] args) {

	        // Requirement 7: Declare an array
	        CampusVehicle[] vehicles;

	        // Requirement 8: Allocate memory
	        vehicles = new CampusVehicle[6];

	        // Create ElectricGolfCart objects
	        ElectricGolfCart golfCart1 = new ElectricGolfCart(
	                90, "muGolf Cart 1", "University Bluffs",
	                true, Color.BLACK);

	        ElectricGolfCart golfCart2 = new ElectricGolfCart(
	                80, "muGolf Cart 2", "Library",
	                true, Color.GREEN);

	        ElectricGolfCart golfCart3 = new ElectricGolfCart(
	                15, "muGolf Cart 3", "Library",
	                true, Color.GREEN);

	        // Create MaintenanceTruck objects
	        MaintenanceTruck maintenanceTruck1 = new MaintenanceTruck(
	                LocalDate.now(), "muTruck 1",
	                "Laurel Hall", true, Color.WHITE);

	        MaintenanceTruck maintenanceTruck2 = new MaintenanceTruck(
	                LocalDate.of(2026, 9, 1), "muTruck 2",
	                "Laurel Hall", true, Color.WHITE);

	        MaintenanceTruck maintenanceTruck3 = new MaintenanceTruck(
	                LocalDate.of(2026, 11, 9), "muTruck 3",
	                "Laurel Hall", true, Color.WHITE);

	        // Requirement 9: Populate the array
	        vehicles[0] = golfCart1;
	        vehicles[1] = golfCart2;
	        vehicles[2] = golfCart3;
	        vehicles[3] = maintenanceTruck1;
	        vehicles[4] = maintenanceTruck2;
	        vehicles[5] = maintenanceTruck3;

	        // Requirement 10: Print each CampusVehicle
	        System.out.println("CAMPUS VEHICLE INFORMATION");

	        for (CampusVehicle vehicle : vehicles) {

	            System.out.println(vehicle);
	            System.out.println("--------------------");
	        }

	        // Requirement 11: Check out each vehicle
	        System.out.println("\nVEHICLE CHECKOUT RESULTS");

	        for (CampusVehicle vehicle : vehicles) {

	            System.out.println("\nVehicle ID: " + vehicle.getId());

	            vehicle.checkOut();

	            // Requirement 12: Print availability
	            System.out.println("Available: " + vehicle.isAvailable());

	            // Determine if the vehicle is still available
	            if (vehicle.isAvailable()) {

	                System.out.println("Checkout unsuccessful.");

	                // Determine the vehicle type
	                if (vehicle instanceof MaintenanceTruck) {

	                    MaintenanceTruck truck =
	                            (MaintenanceTruck) vehicle;

	                    truck.setLastCheckUp(LocalDate.now());

	                    System.out.println("Maintenance date updated.");
	                }

	                else if (vehicle instanceof ElectricGolfCart) {

	                    ElectricGolfCart cart =
	                            (ElectricGolfCart) vehicle;

	                    cart.setBatteryLevel(90);

	                    System.out.println("Battery level updated to 90%.");
	                }

	                // Attempt checkout again
	                vehicle.checkOut();

	                System.out.println("Available after second checkout: "
	                        + vehicle.isAvailable());

	                if (!vehicle.isAvailable()) {
	                    System.out.println("Checkout successful.");
	                } else {
	                    System.out.println("Checkout unsuccessful.");
	                }

	            } else {

	                System.out.println("Checkout successful.");
	            }
	        }
	    }
	}
