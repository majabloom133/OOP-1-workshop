public class Main {

    public static void main(String[] args) {

        // Create a customer object (Anna)
        Customer anna = new Customer(1, "Anna", "anna@email.com");

        // Create an Order object for Anna
        // The order constructor takes customer object as an argument
        Order annasOrder = new Order (101, anna);

        // Add 10 products to the order
        // Each product is created using Product constructor
        annasOrder.addProduct(new Product(1,"Notebook", 50.0));
        annasOrder.addProduct(new Product(2,"Pen", 15.0));
        annasOrder.addProduct(new Product(3,"Backpack", 450.0));
        annasOrder.addProduct(new Product(4,"Water Bottle", 120.0));
        annasOrder.addProduct(new Product(5,"Calculator", 299.0));
        annasOrder.addProduct(new Product(6,"Headphones", 899.0));
        annasOrder.addProduct(new Product(7,"Charger", 199.0));
        annasOrder.addProduct(new Product(8,"Mouse", 350.0));
        annasOrder.addProduct(new Product(9,"USB cable", 89.0));
        annasOrder.addProduct(new Product(10,"Planner", 150.0));

        // Order summary - print customer name, item list and total price
        annasOrder.displaySummary();
        }
}
