import java.util.*;
import java.util.stream.*;

public class MainSol {
    public static void main(String[] args) {

        List<Flight> flights = Arrays.asList(
            new Flight("AZ101", "Roma", "Milano", 85.0, false),
            new Flight("LH204", "Milano", "Francoforte", 140.0, true),
            new Flight("BA550", "Roma", "Londra", 195.0, true),
            new Flight("FR812", "Bologna", "Barcellona", 45.0, true),
            new Flight("AZ308", "Napoli", "Torino", 70.0, false),
            new Flight("AF110", "Venezia", "Parigi", 160.0, true),
            new Flight("IG402", "Roma", "Cagliari", 65.0, false)
        );


        // 1. Partizioniamo lo stream in una mappa con chiavi true (internazionali) e false (nazionali)
        Map<Boolean, List<Flight>> flightsByType = flights.stream()
            .collect(Collectors.partitioningBy(Flight::isInternational));

        // 2. Recuperiamo e stampiamo le due partizioni usando le chiavi booleane
        System.out.println("Voli internazionali: " + flightsByType.get(true));
        System.out.println("Voli nazionali: " + flightsByType.get(false));
    }
}

class Flight {
    private String code;
    private String origin;
    private String destination;
    private double price;
    private boolean international;

    public Flight(String code, String origin, String destination, double price, boolean international) {
        this.code = code;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.international = international;
    }

    public String getCode() { return code; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public boolean isInternational() { return international; }

    @Override
    public String toString() {
        return String.format("%s (%s -> %s) - €%.2f", code, origin, destination, price);
    }
}
