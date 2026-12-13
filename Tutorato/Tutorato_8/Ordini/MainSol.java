import java.util.*;
import java.util.stream.*;

public class MainSol {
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

        // 1. Appiattiamo gli ordini in uno stream di prodotti e raggruppiamo sommando i prezzi
        Map<String, Double> revenueByCategory = orders.stream()
            .flatMap(order -> order.getProducts().stream()) // Da Stream<Order> a Stream<Product>
            .collect(Collectors.groupingBy(
                Product::getCategory,                        // Chiave: categoria del prodotto
                Collectors.summingDouble(Product::getPrice)  // Valore: somma dei prezzi (Double)
            ));

        // 2. Stampiamo il fatturato formattato a due cifre decimali
        System.out.println("Fatturato totale per categoria:");
        revenueByCategory.forEach((category, totalRevenue) -> 
            System.out.printf("%s: €%.2f%n", category, totalRevenue)
        );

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
