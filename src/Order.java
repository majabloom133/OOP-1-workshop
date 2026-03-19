import java.util.List;
import java.util.ArrayList;

public class Order {
    // Fields
    private int id;
    // This connects the order to one specific customer
    // Uses class 'customer' as a Fields variable
    private Customer customer;
    // This allows an order to contain many products
    // Uses 'Product' class in a list
    private List<Product> products = new ArrayList<>();

    // Constructor
    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        // Creates an empty order for products
        this.products = new ArrayList<>();
    }

    // Method to add a product to list
    public void addProduct(Product product) {
        this.products.add(product);
    }

    // Method to calculate the total price of all the products in the order
    public double calculateTotalPrice() {
        double total = 0.0;

        // for-each loop through each product 'p' in the list 'products'
        for (Product p : products) {
            // Add the price of the current product to the total
            total += p.getPrice();
        }
        return total;
    }

    // Method to show the summary of the order as requested
    public void displaySummary() {
        System.out.println("--- Order Summary ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Number of products: " + products.size());

        // Loop through and print each product name
        for (Product p : products) {
            System.out.println("- " + p.getName() + ": " + p.getPrice() + " SEK");
        }
        System.out.println("------------------");
        System.out.println("Total Price: " + calculateTotalPrice() + " SEK");
    }

    // Getters / Setters
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

}
