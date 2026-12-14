package edu.monmouth.campusvehicle;

public class CampusVehicle {
	private String id;
	private String location;
	private boolean available;
	private Color color;
	private static final String DEFAULT_ID = "UNKNOWN";
	private static final String DEFAULT_LOCATION = "UNKNOWN";
	private static final boolean DEFAULT_AVAILABLE = true;
	
	public CampusVehicle(String id, String location, boolean available)
			throws CampusVehicleException {
	
		this(id, location, available, Color.UNKNOWN);
		
	}
	public CampusVehicle() throws CampusVehicleException {
	
		this(DEFAULT_ID, DEFAULT_LOCATION, DEFAULT_AVAILABLE,Color.UNKNOWN);
	}
	
	public CampusVehicle(String id, String location, boolean available, Color color) 
			throws CampusVehicleException {
				
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(color);
	}
	public String getId() {
		return id;
	}
	public Color getColor() {
		return color;
	}
	public void setColor(Color color) {
		if (color != null) {
		this.color = color;
		} else {
			this.color = Color.UNKNOWN;
		}
	}
	public void setId(String id) throws CampusVehicleException {
		
		if (DEFAULT_ID.equals(id)) {
			this.id = DEFAULT_ID;
			return;
		}
		if (id == null || id.isEmpty()) {
			throw new CampusVehicleException("ID cannot be null or empty.");
		}
		
		if (id.length() < CampusVehicleConstants.MIN_ID_LENGTH ||
			id.length() > CampusVehicleConstants.MAX_ID_LENGTH) {
			
			throw new CampusVehicleException("Invalid ID length.");
		}
		if (!id.toUpperCase().startsWith("MU") ) {
			throw new CampusVehicleException("ID must begin with MU.");
		}
		this.id = id.toLowerCase();
		
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) throws CampusVehicleException {

		if (DEFAULT_LOCATION.equals(location)) {
			this.location = DEFAULT_LOCATION;
			return;
		}
		if (location == null) {
			throw new CampusVehicleException("Location cannot be null.");
		}
		boolean validLocation = false;
		
		for (String valid : CampusVehicleConstants.VALID_LOCATIONS) {
			if (valid.equalsIgnoreCase(location)) {
				validLocation = true;
				break;
			}
		}
		if (!validLocation) {
			throw new CampusVehicleException("Invalid campus location.");
		}
		this.location = location;
		
		}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public void checkOut() throws CampusVehicleException {
		if (!isAvailable()) {
			throw new CampusVehicleException("Vehicle is not available for checkout.");
		}
		setAvailable(false);
	}
	public void returnVehicle() {
		available = true;
	}	
	
	 @Override
	    public String toString() {

	        return "ID: " + getId() +
	                "\nLocation: " + getLocation() +
	                "\nAvailable: " + isAvailable() +
	                "\nColor: " + getColor();
	    }
	}

	
