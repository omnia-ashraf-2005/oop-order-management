//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Store store = new Store();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            showMenu();

            try {

                int choice = readInt("Choose an option: ");

                switch (choice) {

                    case 1:
                        viewProducts();
                        break;

                    case 2:
                        createOrder();
                        break;

                    case 3:
                        addProductToOrder();
                        break;

                    case 4:
                        removeProductFromOrder();
                        break;

                    case 5:
                        viewOrderDetails();
                        break;

                    case 6:
                        payForOrder();
                        break;

                    case 7:
                        shipOrder();
                        break;

                    case 8:
                        deliverOrder();
                        break;

                    case 9:
                        cancelOrder();
                        break;

                    case 10:
                        viewAllOrders();
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Error: Invalid option. Please choose a number from the menu.");
                }

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());

            }

            System.out.println();
        }
    }

    // Display the menu
    public static void showMenu() {

        System.out.println("===== ShopEase Order Manager =====");

        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    // Read an integer
    public static int readInt(String message) {

        System.out.print(message);

        String input = scanner.nextLine();

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid number.");
        }
    }

    // Read a double
    public static double readDouble(String message) {

        System.out.print(message);

        String input = scanner.nextLine();

        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid number.");
        }
    }

    // Read text
    public static String readText(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    // Format money
    public static String money(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }

    // Option 1: View products
    public static void viewProducts() {

        System.out.println("\n--- Product Catalog ---");

        System.out.printf("%-5s %-22s %-10s %s%n",
                "ID", "Name", "Price", "Pricing");

        for (Product product : store.getCatalog()) {

            System.out.printf("%-5s %-22s %-10s %s%n",
                    product.getId(),
                    product.getName(),
                    money(product.getBasePrice()),
                    product.getPricingNote());
        }
    }

    // Option 2: Create new order
    public static void createOrder() {

        String customerName = readText("Customer name: ");

        Order order = store.createOrder(customerName);

        System.out.println(
                "Order " + order.getOrderId()
                        + " created for " + order.getCustomerName()
                        + ". Status: " + order.getStatus());
    }

    // Option 3: Add product to order
    public static void addProductToOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        String productId = readText("Product ID: ");

        Product product = store.findProduct(productId);

        int quantity = readInt("Quantity: ");

        OrderItem item = order.addItem(product, quantity);

        System.out.println(
                "Added " + quantity + " x " + product.getName()
                        + " to " + order.getOrderId()
                        + ". Now: quantity " + item.getQuantity()
                        + ", line total " + money(item.getTotal()));
    }

    // Option 4: Remove product from order
    public static void removeProductFromOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        String productId = readText("Product ID: ");

        order.removeItem(productId);

        System.out.println(
                "Removed " + productId + " from "
                        + order.getOrderId()
                        + ". New total: " + money(order.calculateTotal()));
    }

    // Option 5: View order details
    public static void viewOrderDetails() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        System.out.println("\n----------------------------------------------");

        System.out.println(
                "Order: " + order.getOrderId()
                        + "    Customer: " + order.getCustomerName());

        System.out.println(
                "Status: " + order.getStatus()
                        + " (" + order.getStatus().getLabel() + ")");

        System.out.println("----------------------------------------------");

        System.out.printf("%-3s %-22s %-6s %s%n",
                "#", "Product", "Qty", "Line Total");

        List<OrderItem> items = order.getItems();

        if (items.isEmpty()) {

            System.out.println("(no items yet)");

        } else {

            int number = 1;

            for (OrderItem item : items) {

                System.out.printf("%-3d %-22s %-6d %s%n",
                        number,
                        item.getProduct().getName(),
                        item.getQuantity(),
                        money(item.getTotal()));

                number++;
            }
        }

        System.out.println("----------------------------------------------");

        System.out.println(
                "Order Total: " + money(order.calculateTotal()));

        if (order.getStatus() != OrderStatus.PENDING
                && order.getStatus() != OrderStatus.CANCELLED) {

            System.out.println(
                    "Payment Method: " + order.getPaymentMethodName());

            System.out.println(
                    "Payment Fee: " + money(order.getPaymentFee()));

            System.out.println(
                    "Amount Charged: " + money(order.getAmountPaid()));
        }

        System.out.println("----------------------------------------------");
    }

    // Option 6: Pay for order
    public static void payForOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        System.out.println(
                "Order total: " + money(order.calculateTotal()));

        System.out.println("Payment Methods:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");

        int choice = readInt("Choose payment method: ");

        PaymentMethod method;

        switch (choice) {

            case 1:

                method = new CashOnDelivery();

                break;

            case 2:

                String holderName =
                        readText("Card holder name: ");

                String cardNumber =
                        readText("Card number: ");

                double limit =
                        readDouble("Available limit: ");

                method = new CardPayment(
                        holderName, cardNumber, limit);

                break;

            case 3:

                String phone =
                        readText("Phone number: ");

                double balance =
                        readDouble("Wallet balance: ");

                method = new WalletPayment(phone, balance);

                break;

            default:

                throw new IllegalArgumentException(
                        "Invalid payment method.");
        }

        double total = order.calculateTotal();

        double fee = method.calculateFee(total);

        double amount = total + fee;

        boolean success = order.pay(method);

        if (success) {

            System.out.println("Payment successful!");

            System.out.println(
                    "Payment Method: " + method.getName());

            System.out.println("Order Total: " + money(total));

            System.out.println("Payment Fee: " + money(fee));

            System.out.println("Amount Charged: " + money(amount));

            System.out.println(
                    "Status: " + order.getStatus());

        } else {

            System.out.println(
                    "Payment declined by " + method.getName()
                            + ". Order " + order.getOrderId()
                            + " is still PENDING.");
        }
    }

    // Option 7: Ship order
    public static void shipOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        order.ship();

        System.out.println(
                "Order " + order.getOrderId()
                        + " is now SHIPPED.");
    }

    // Option 8: Deliver order
    public static void deliverOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        order.deliver();

        System.out.println(
                "Order " + order.getOrderId()
                        + " is now DELIVERED.");
    }

    // Option 9: Cancel order
    public static void cancelOrder() {

        String orderId = readText("Order ID: ");

        Order order = store.findOrder(orderId);

        double refund = order.cancel();

        System.out.println(
                "Order " + order.getOrderId()
                        + " has been CANCELLED.");

        if (refund > 0) {

            System.out.println(
                    "Refund amount: " + money(refund));

            System.out.println(
                    "Payment fee not refunded: "
                            + money(order.getPaymentFee()));

        } else {

            System.out.println("No refund is needed.");
        }
    }

    // Option 10: View all orders
    public static void viewAllOrders() {

        List<Order> orders = store.getAllOrders();

        if (orders.isEmpty()) {

            System.out.println("No orders yet.");

            return;
        }

        System.out.printf("%-12s %-20s %-10s %-12s %s%n",
                "Order ID", "Customer", "Lines", "Total", "Status");

        for (Order order : orders) {

            System.out.printf("%-12s %-20s %-10d %-12s %s%n",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getItems().size(),
                    money(order.calculateTotal()),
                    order.getStatus());
        }
    }
}