import java.util.*;
import java.util.stream.*;

public class MainSol {
    public static void main(String[] args) {

        List<VideoGame> games = Arrays.asList(
            new VideoGame("The Witcher 3", "CD Projekt Red", "RPG", 29.99, 100),
            new VideoGame("Cyberpunk 2077", "CD Projekt Red", "RPG", 39.99, 60),
            new VideoGame("Hollow Knight", "Team Cherry", "Metroidvania", 14.99, 30),
            new VideoGame("Elden Ring", "FromSoftware", "RPG", 59.99, 120),
            new VideoGame("Ori and the Blind Forest", "Moon Studios", "Metroidvania", 19.99, 12),
            new VideoGame("Hades", "Supergiant Games", "Roguelike", 24.99, 25),
            new VideoGame("Dead Cells", "Motion Twin", "Roguelike", 24.99, 20)
        );

        // Filtriamo i giochi RPG, estraiamo il prezzo e calcoliamo la media (OptionalDouble)
        double avgRpgPrice = games.stream()
            .filter(game -> "RPG".equals(game.getGenre())) // 1. Mantiene solo i giochi RPG
            .mapToDouble(VideoGame::getPrice)              // 2. Converte in DoubleStream
            .average()                                     // 3. Calcola la media (OptionalDouble)
            .orElse(0.0);                                  // 4. Valore di fallback se non ci sono RPG

        System.out.printf("Prezzo medio dei giochi RPG: €%.2f%n", avgRpgPrice);
    }
}

class VideoGame {
    private String title;
    private String studio;
    private String genre;
    private double price;
    private int estimatedHours;

    public VideoGame(String title, String studio, String genre, double price, int estimatedHours) {
        this.title = title;
        this.studio = studio;
        this.genre = genre;
        this.price = price;
        this.estimatedHours = estimatedHours;
    }

    public String getTitle() { return title; }
    public String getStudio() { return studio; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }
    public int getEstimatedHours() { return estimatedHours; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s - €%.2f - %d ore", title, studio, genre, price, estimatedHours);
    }
}
