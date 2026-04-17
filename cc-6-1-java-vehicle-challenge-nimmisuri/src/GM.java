import java.util.Arrays;

/**
 * Constructs a new GM vehicle with specified characteristics.
 * Automatically sets the make to "GM" and validates the vehicle type.
 * extending the AutonomousVehicle class.
 * @author nimmis
 */
class GM extends AutonomousVehicle {
    private String vehicleType;
    /** Valid vehicle types that GM produces */
    private static final String[] VALID_TYPES = {"pod", "robotaxi", "car"};

    //call the superclass constructor with "GM" as the make
    public GM(int autonomyLevel, String model, String color, String vehicleType) {
        super(autonomyLevel, "GM", model, color);
        //validate and set the vehicle type
        setVehicleType(vehicleType);
    }

    //method validates and sets the vehicle type for the GM vehicle.
    private void setVehicleType(String type) {
        //convert input to lowercase and check if it's in the valid types array
        if (Arrays.asList(VALID_TYPES).contains(type.toLowerCase())) {
            //store the validated type in lowercase
            this.vehicleType = type.toLowerCase();
        } else {
            //throw exception if the type is not valid
            throw new IllegalArgumentException("Invalid vehicle type. Must be pod, robotaxi, or car");
        }
    }

    @Override
    public String toString() {
        return String.format("GM: {Level: %d, Model: %s, Color: %s, Direction: %s, Type: %s}",
                autonomyLevel, model, color, direction, vehicleType);
    }
}
