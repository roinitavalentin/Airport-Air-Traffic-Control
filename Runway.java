package org.example;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Runway<T extends Airplane> {
    public enum Status {
        FREE,
        OCCUPIED;
    }
    private final String id;
    private final String utility;
    private final String acceptedPlaneType;
    private PriorityQueue<T> priorityQueue;
    private Status status;
    private LocalTime maneuverStartTime;

    // Comparator for prioritizing airplanes based on utility
    private Comparator<T> airplaneComparator;

    public Runway(String id, String utility, String acceptedPlaneType) {
        this.id = id;
        this.utility = utility;
        this.acceptedPlaneType = acceptedPlaneType;

        // Define comparator based on utility type
        if ("landing".equals(utility)) {
            this.airplaneComparator = Airplane::landingCompareTo;
        } else if ("takeoff".equals(utility)) {
            this.airplaneComparator = Airplane::departureCompareTo;
        } else {
            throw new IllegalArgumentException("Utility must be 'landing' or 'takeoff'");
        }

        this.priorityQueue = new PriorityQueue<>(this.airplaneComparator);
        this.status = Status.FREE;
    }

    public void addPlane(T airplane, LocalTime timestamp) throws IncorrectRunwayException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        if (!airplane.type.equals(this.acceptedPlaneType)
                || (airplane.desiredDepartureTime != null && this.utility.equals("landing") )
                || (airplane.desiredArrivalTime != null && this.utility.equals("takeoff") )) {
            throw new IncorrectRunwayException(
                    timestamp.format(formatter) + " | The chosen runway for allocating the plane is incorrect"
            );
        }

        priorityQueue.add(airplane);
    }
    public String getId() {
        return id;
    }
    public String getRunwayDetails(LocalTime startTime) {
        if (this.status == Status.OCCUPIED) {
            long minutesDifference = Duration.between(this.maneuverStartTime, startTime).toMinutes();
            if (this.utility.equals("landing")) {
                if (minutesDifference > 10) {
                    this.status = Status.FREE;
                }
            } else {
                if (minutesDifference > 5 ) {
                    this.status = Status.FREE;
                }
            }
        }
        String string = this.id + " - " + this.status.toString();
        PriorityQueue<T> queueCopy = new PriorityQueue<>(this.priorityQueue);
        while (!queueCopy.isEmpty()) {
            string += "\n";
            string += queueCopy.poll().toStringNoTime();
        }
        return string;
    }

    public void getManeuverPermission(LocalTime startTime) throws UnavailableRunwayException{
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        if (this.status == Status.FREE) {
            if (priorityQueue.isEmpty()) {
                throw new UnavailableRunwayException(startTime.format(formatter) + " | The chosen runway for" +
                        " maneuver is currently occupied"
                );
            }
            this.maneuverStartTime = startTime;
            this.status = Status.OCCUPIED;
            T airplane = priorityQueue.poll();
            if (this.utility.equals("landing")) {
                airplane.setStatus(Airplane.Status.LANDED);
                airplane.setArrivalTime(startTime);
            }
            if (this.utility.equals("takeoff")) {
                airplane.setStatus(Airplane.Status.DEPARTED);
                airplane.setDepartureTime(startTime);
            }
        } else if (this.status == Status.OCCUPIED) {
            long minutesDifference = Duration.between(this.maneuverStartTime, startTime).toMinutes();
            if (this.utility.equals("landing")) {
                if (minutesDifference > 10) {
                    if (priorityQueue.isEmpty()) {
                        throw new UnavailableRunwayException(startTime.format(formatter) + " | The chosen runway for" +
                                " maneuver is currently occupied"
                        );
                    }
                    T airplane = priorityQueue.poll();
                    this.maneuverStartTime = startTime;
                    airplane.setStatus(Airplane.Status.LANDED);
                    airplane.setArrivalTime(startTime);
                } else {
                    throw new UnavailableRunwayException(startTime.format(formatter) + " | The chosen runway for" +
                            " maneuver is currently occupied"
                    );
                }
            } else {
                if (minutesDifference > 5 ) {
                    if (priorityQueue.isEmpty()) {
                        throw new UnavailableRunwayException(startTime.format(formatter) + " | The chosen runway for" +
                                " maneuver is currently occupied"
                        );
                    }
                    T airplane = priorityQueue.poll();
                    this.maneuverStartTime = startTime;
                    airplane.setStatus(Airplane.Status.DEPARTED);
                    airplane.setDepartureTime(startTime);
                } else {
                    throw new UnavailableRunwayException(startTime.format(formatter) + " | The chosen runway for" +
                            " maneuver is currently occupied"
                    );
                }
            }
        }
    }
}