package org.example;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class WideBodyAirplane extends Airplane {
    public WideBodyAirplane(String model, String flightID, String departureLocation,
                            String arrivalLocation, LocalTime time) {
        super(model, flightID, departureLocation, arrivalLocation, time);
        super.type = "wide body";
    }
    @Override
    public String toString(LocalTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return time.format(formatter) + " | Wide Body - " + super.toString(time);
    }

    public String toStringNoTime() {
        return "Wide Body - " + super.toStringNoTime();
    }
}
