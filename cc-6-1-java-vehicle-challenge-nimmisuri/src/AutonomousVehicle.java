/**
 * Central class for managing autonomous vehicles and their basic functionalities.
 * This class handles vehicle attributes and directional navigation.
 * @author nimmis
 */
class AutonomousVehicle {
    protected int autonomyLevel;
    protected String make;
    protected String model;
    protected String color;
    protected String direction;

    /**
     * Constructs a new autonomous vehicle with specified characteristics.
     * Sets the initial direction to North by default.
     *
     * @param autonomyLevel The level of autonomy for the vehicle
     * @param make The manufacturer of the vehicle
     * @param model The model name/number of the vehicle
     * @param color The color of the vehicle
     */

    public AutonomousVehicle(int autonomyLevel, String make, String model, String color) {
        this.autonomyLevel = autonomyLevel;
        this.make = make;
        this.model = model;
        this.color = color;
        this.direction = "N"; //setting default direction to North
    }

    /**
     * Calculates and sets the final direction of the vehicle after executing a series of turns.
     * Uses cardinal directions (N, E, S, W) and processes right (R) and left (L) turns.
     *
     * @param turns An array of strings containing the sequence of turns ("R" for right, "L" for left)
     */

    public void final_direction(String[] turns) {
        String[] directions = {"N", "E", "S", "W"};
        int currentIndex = 0; //start facing North (index 0)

        for (String turn : turns) {
            if (turn.equals("R")) {
                currentIndex = (currentIndex + 1) % 4;
            } else if (turn.equals("L")) {
                currentIndex = (currentIndex - 1 + 4) % 4;
            }
        }
        this.direction = directions[currentIndex];
    }
}