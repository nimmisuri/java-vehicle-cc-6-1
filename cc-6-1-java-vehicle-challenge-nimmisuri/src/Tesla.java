/**
 * Represents a Tesla vehicle, extending the AutonomousVehicle class.
 * This class includes the Tesla-specific attributes and behaviors.
 * @author nimmis
 */
class Tesla extends AutonomousVehicle {
    private String network;

    /**
     *  @param autonomyLevel The level of autonomy for the Tesla vehicle
     *  @param model The model of the Tesla (e.g., "Model S", "Model 3", "Model X", "Model Y")
     *  @param color The color of the Tesla vehicle
*/
    public Tesla(int autonomyLevel, String model, String color) {
        //call superclass constructor with "Tesla" as the make
        super(autonomyLevel, "Tesla", model, color);
        //set the default network for Tesla vehicles
        this.network = "Autopilot";
    }

    @Override
    public String toString() {
        return String.format("Tesla: {Level: %d, Model: %s, Color: %s, Direction: %s, Network: %s}",
                autonomyLevel, model, color, direction, network);
    }
}
