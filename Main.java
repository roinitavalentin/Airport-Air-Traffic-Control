package org.example;
import java.io.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AirportManager airportManager = new AirportManager();

        if (args.length == 0) {
            System.out.println("No arguments");
            return;
        }

        String inputFilePath = "src/main/resources/" + args[0].trim() + "/input.in";
        String outputFilePath = "src/main/resources/" + args[0].trim();

        try (Scanner scanner = new Scanner(new File(inputFilePath))) {
            while (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                String[] inputParts = input.split(" - ");

                // Adding a runway
                if (inputParts[1].equals("add_runway_in_use")) {
                    if (inputParts[4].equals("wide body")) {
                        airportManager.addRunway(new Runway<WideBodyAirplane>(
                                inputParts[2].trim(), inputParts[3].trim(), inputParts[4].trim()));
                    } else if (inputParts[4].equals("narrow body")) {
                        airportManager.addRunway(new Runway<NarrowBodyAirplane>(
                                inputParts[2].trim(), inputParts[3].trim(), inputParts[4].trim()));
                    }
                }

                // Adding a plane to an existing runway
                if (inputParts[1].equals("allocate_plane")) {
                    Runway<? extends Airplane> runway = airportManager.getRunway(inputParts[8]);
                    if (inputParts[2].equals("wide body")) {
                        WideBodyAirplane plane = new WideBodyAirplane(inputParts[3], inputParts[4], inputParts[5],
                                inputParts[6], LocalTime.parse(inputParts[7]));
                        if (inputParts.length == 10) {
                            plane.setEmergency();
                        }
                        Runway<WideBodyAirplane> wideBodyRunway = (Runway<WideBodyAirplane>) runway;
                        try {
                            wideBodyRunway.addPlane(plane, LocalTime.parse(inputParts[0]));
                            airportManager.addAirplane(plane);
                        } catch (IncorrectRunwayException e) {
                            airportManager.removeAirplane(plane);
                            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFilePath
                                    + "/board_exceptions.out", true))) {
                                writer.println(e.getMessage());
                            } catch (IOException exception) {
                                System.err.println("Error while writing to the file: " + exception.getMessage());
                            }
                        }
                    } else if (inputParts[2].equals("narrow body")) {
                        NarrowBodyAirplane plane = new NarrowBodyAirplane(inputParts[3], inputParts[4], inputParts[5],
                                inputParts[6], LocalTime.parse(inputParts[7]));
                        if (inputParts.length == 10) {
                            plane.setEmergency();
                        }
                        Runway<NarrowBodyAirplane> narrowBodyAirplaneRunway = (Runway<NarrowBodyAirplane>) runway;
                        try {
                            narrowBodyAirplaneRunway.addPlane(plane, LocalTime.parse(inputParts[0]));
                            airportManager.addAirplane(plane);
                        } catch (IncorrectRunwayException e) {
                            airportManager.removeAirplane(plane);
                            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFilePath
                                    + "/board_exceptions.out", true))) {
                                writer.println(e.getMessage());
                            } catch (IOException exception) {
                                System.err.println("Error while writing to the file: " + exception.getMessage());
                            }
                        }
                    }
                }

                // Printing the info of a flight
                if (inputParts[1].equals("flight_info")) {
                    try (PrintWriter writer = new PrintWriter(new FileWriter(outputFilePath + "/flight_info.out", true))) {
                        Airplane airplane = airportManager.getAirplane(inputParts[2]);
                        if (airplane != null) {
                            writer.println(airplane.toString(LocalTime.parse(inputParts[0])));
                        } else {
                            writer.println("Airplane not found: " + inputParts[2]);
                        }
                    } catch (IOException e) {
                        System.err.println("Error while writing to the file: " + e.getMessage());
                    }
                }

                // Printing the info of a runway
                if (inputParts[1].equals("runway_info")) {
                    Runway<? extends Airplane> runway = airportManager.getRunway(inputParts[2]);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH-mm-ss");
                    try (PrintWriter writer = new PrintWriter(new FileWriter(outputFilePath
                            + "/runway_info_" + inputParts[2] + "_"
                            + LocalTime.parse(inputParts[0]).format(formatter) + ".out", true))) {
                        if (runway != null) {
                            writer.println(runway.getRunwayDetails(LocalTime.parse(inputParts[0])));
                        } else {
                            writer.println("Runway not found: " + inputParts[2]);
                        }
                    } catch (IOException e) {
                        System.err.println("Error while writing to the file: " + e.getMessage());
                    }
                }

                // Asking for permission for maneuver
                if (inputParts[1].equals("permission_for_maneuver")) {
                    Runway<? extends Airplane> runway = airportManager.getRunway(inputParts[2]);
                    try {
                        runway.getManeuverPermission(LocalTime.parse(inputParts[0]));
                    } catch (UnavailableRunwayException e) {
                        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFilePath
                                + "/board_exceptions.out", true))) {
                            writer.println(e.getMessage());
                        } catch (IOException exception) {
                            System.err.println("Error while writing to the file: " + exception.getMessage());
                        }
                    }
                }

                // Exit the program
                if (inputParts[1].equals("exit")){
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found: " + inputFilePath);
        }
    }
}
