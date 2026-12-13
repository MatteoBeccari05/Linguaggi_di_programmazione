import java.util.*;
import java.util.stream.*;

public class MainSol {
    public static void main(String[] args) {

        List<Course> courses = Arrays.asList(
            new Course("Java Masterclass", "Marco Rossi", "Programmazione", 49.99, 42),
            new Course("Python per Data Science", "Laura Bianchi", "Data Science", 59.99, 35),
            new Course("Spring Boot Avanzato", "Marco Rossi", "Programmazione", 69.99, 28),
            new Course("UI/UX Design Essentials", "Giulia Verdi", "Design", 39.99, 18),
            new Course("Machine Learning Pratico", "Laura Bianchi", "Data Science", 79.99, 50),
            new Course("Figma da Zero", "Giulia Verdi", "Design", 29.99, 12),
            new Course("Docker e Kubernetes", "Luca Neri", "DevOps", 54.99, 22)
        );
        Map<String, Optional<Course>> mostExpensiveByCategory = courses.stream()
            .collect(Collectors.groupingBy(
                Course::getCategory,                                      // Chiave: la categoria
                Collectors.maxBy(Comparator.comparingDouble(Course::getPrice)) // Valore: Optional del corso più caro
            ));

        System.out.println("Prezzo massimo per categoria:");
        mostExpensiveByCategory.forEach((category, courseOpt) -> 
            // Estraiamo il prezzo solo se il corso è presente nell'Optional
            courseOpt.ifPresent(course -> 
                System.out.printf("%s: €%.2f%n", category, course.getPrice())
            )
        );

    }
}

class Course {
    private String title;
    private String instructor;
    private String category;
    private double price;
    private int durationHours;

    public Course(String title, String instructor, String category, double price, int durationHours) {
        this.title = title;
        this.instructor = instructor;
        this.category = category;
        this.price = price;
        this.durationHours = durationHours;
    }

    public String getTitle() { return title; }
    public String getInstructor() { return instructor; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getDurationHours() { return durationHours; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s - €%.2f - %d ore", title, instructor, category, price, durationHours);
    }
}
