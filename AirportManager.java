package org.example;

import java.util.HashMap;

public class AirportManager {
    // Use a wildcard to accept any subclass of Airplane for runways
    private final HashMap<String, Runway<? extends Airplane>> runways = new HashMap<>();
    private final HashMap<String, Airplane> allAirplanes = new HashMap<>();

    public void addRunway(Runway<? extends Airplane> runway) {
        runways.put(runway.getId(), runway);
    }

    public Runway<? extends Airplane> getRunway(String id) {
        return runways.get(id);
    }

    public void addAirplane(Airplane airplane) {
        allAirplanes.put(airplane.flightID, airplane);
    }

    public Airplane getAirplane(String flightID) {
        return allAirplanes.get(flightID);
    }

    public void removeAirplane(Airplane airplane) {
        allAirplanes.remove(airplane.flightID);
    }
}
