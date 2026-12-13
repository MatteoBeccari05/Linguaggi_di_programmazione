import java.util.*;
import java.util.stream.*;

public class MainSolSort {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order("ORD-001", "Alice", Arrays.asList(
                new Product("Laptop", "Elettronica", 999.99),
                new Product("Mouse Wireless", "Elettronica", 29.99)
            )),
            new Order("ORD-002", "Bob", Arrays.asList(
                new Product("Scrivania", "Arredamento", 249.50),
                new Product("Sedia Ergonomica", "Arredamento", 189.00),
                new Product("Lampada LED", "Arredamento", 35.00)
            )),
            new Order("ORD-003", "Alice", Arrays.asList(
                new Product("Tastiera Meccanica", "Elettronica", 89.99),
                new Product("Monitor 27\"", "Elettronica", 279.00)
            )),
            new Order("ORD-004", "Carla", Arrays.asList(
                new Product("Zaino Porta PC", "Accessori", 49.99),
                new Product("Mouse Wireless", "Elettronica", 29.99)
            ))
        );

        // Pipeline completa: appiattimento -> estrazione nome -> deduplicazione -> ordinamento
        List<String> uniqueSortedProductNames = orders.stream()
            .flatMap(order -> order.getProducts().stream()) // 1. Stream<Order> -> Stream<Product> (9 elementi)
            .map(Product::getName)                          // 2. Stream<Product> -> Stream<String>
            .distinct()                                     // 3. Rimuove il duplicato "Mouse Wireless" (8 elementi)
            .sorted()                                       // 4. Ordina alfabeticamente (ordine naturale di String)
            .collect(Collectors.toList());                  // 5. Raccoglie in una List<String>

        System.out.println("Prodotti unici in ordine alfabetico:");
        uniqueSortedProductNames.forEach(System.out::println);
    }
}

class Order {
    private String orderId;
    private String customer;
    private List<Product> products;

    public Order(String orderId, String customer, List<Product> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = products;
    }

    public String getOrderId() { return orderId; }
    public String getCustomer() { return customer; }
    public List<Product> getProducts() { return products; }
}

class Product {
    private String name;
    private String category;
    private double price;

    public Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("%s (%s) - €%.2f", name, category, price);
    }
}
