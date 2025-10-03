package org.example;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Airplane {
    public enum Status {
        WAITING_FOR_TAKEOFF,
        DEPARTED,
        WAITING_FOR_LANDING,
        LANDED
    }

    String model;
    String flightID;
    String departureLocation;
    String arrivalLocation;
    LocalTime desiredDepartureTime;
    LocalTime desiredArrivalTime;
    LocalTime departureTime;
    LocalTime arrivalTime;
    Status status;
    String type;  // Wide-body or narrow-body
    boolean emergency;

    public Airplane(String model, String flightID, String departureLocation,
                    String arrivalLocation, LocalTime time) {
        this.model = model;
        this.flightID = flightID;
        this.departureLocation = departureLocation;
        this.arrivalLocation = arrivalLocation;
        this.emergency = false;
        setStatus(time);
    }

    public void setStatus(LocalTime time) {
        if (departureLocation.equals("Bucharest")) {
            this.desiredDepartureTime = time;
            this.status = Status.WAITING_FOR_TAKEOFF;
        } else {
            this.desiredArrivalTime = time;
            this.status = Status.WAITING_FOR_LANDING;
        }
    }

    public String toString(LocalTime time) {
        String plane = "";
        plane += model + " - " + flightID + " - " + departureLocation + " - " + arrivalLocation + " - "
                + status.name() + " - ";
        if (status == Status.WAITING_FOR_LANDING) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredArrivalTime.format(formatter);
        }
        if (status == Status.WAITING_FOR_TAKEOFF) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredDepartureTime.format(formatter);
        }
        if (status == Status.LANDED) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredArrivalTime.format(formatter) + " - " + arrivalTime.format(formatter);
        }
        if (status == Status.DEPARTED) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredDepartureTime.format(formatter) + " - " + departureTime.format(formatter);
        }
        return plane;
    }

    public String toStringNoTime() {
        String plane = "";
        plane += model + " - " + flightID + " - " + departureLocation + " - " + arrivalLocation + " - "
                + status.name() + " - ";
        if (status == Status.WAITING_FOR_LANDING) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredArrivalTime.format(formatter);
        }
        if (status == Status.WAITING_FOR_TAKEOFF) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            plane += desiredDepartureTime.format(formatter);
        }
        return plane;
    }

    public void setEmergency() {
        if (status == Status.WAITING_FOR_LANDING) {
            this.emergency = true;
        }
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    // Prioritize emergency landings, then compare by wanted arrival time
    public int landingCompareTo(Airplane plane) {
        if (!plane.emergency && this.emergency) {
            return -1; // this plane has higher priority (emergency)
        }
        if (plane.emergency && !this.emergency) {
            return 1; // this plane has lower priority (no emergency)
        }
        return this.desiredArrivalTime.compareTo(plane.desiredArrivalTime);
    }

    // Compare by wanted departure time
    public int departureCompareTo(Airplane plane) {
        return this.desiredDepartureTime.compareTo(plane.desiredDepartureTime);
    }
}