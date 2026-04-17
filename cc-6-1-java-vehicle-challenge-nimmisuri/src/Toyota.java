import java.time.DayOfWeek;
import java.time.LocalDate;

class Toyota extends AutonomousVehicle {
    private boolean isLyft;

    /**
     * Represents a Toyota vehicle, extending the AutonomousVehicle class.
     * This class includes Toyota-specific attributes and determines if the vehicle
     * is being used for Lyft service based on the day of the week.
     */

    public Toyota(int autonomyLevel, String model, String color) {
        /** verifies whether the Toyota is currently in Lyft service */
        super(autonomyLevel, "Toyota", model, color);
        this.isLyft = checkIfLyft();
    }

    /**
     * Determines if the vehicle is being used for Lyft service.
     * Currently, the vehicle is considered a Lyft vehicle only on weekends.
     *
     * @return true if the current day is Saturday or Sunday, false otherwise
     */
    private boolean checkIfLyft() {
        LocalDate today = LocalDate.now();
        DayOfWeek day = today.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    @Override
    public String toString() {
        return String.format("Toyota: {Level: %d, Model: %s, Color: %s, Direction: %s, IsLyft: %s}",
                autonomyLevel, model, color, direction, isLyft);
    }
}

