package org.example;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NarrowBodyAirplane extends Airplane {
    public NarrowBodyAirplane(String model, String flightID, String departureLocation,
                              String arrivalLocation, LocalTime time) {
        super(model, flightID, departureLocation, arrivalLocation, time);
        super.type = "narrow body";
    }
    @Override
    public String toString(LocalTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return time.format(formatter) + " | Narrow Body - " + super.toString(time);
    }

    public String toStringNoTime() {
        return "Narrow Body - " + super.toStringNoTime();
    }
}
