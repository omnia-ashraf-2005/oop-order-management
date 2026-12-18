
    import java.util.ArrayList;
import java.util.List;

    public class Store {

        private List<Product> catalog;
        private List<Order> orders;
        private int nextOrderNumber;

        public Store() {

            catalog = new ArrayList<>();
            orders = new ArrayList<>();

            nextOrderNumber = 1001;

            catalog.add(new RegularProduct(
                    "P1", "Wireless Mouse", 350.00));

            catalog.add(new BulkProduct(
                    "P2", "USB-C Cable", 120.00, 5, 10));

            catalog.add(new FragileProduct(
                    "P3", "Glass Vase", 480.00, 30.00));

            catalog.add(new BulkProduct(
                    "P4", "Notebook A5", 45.00, 10, 15));

            catalog.add(new RegularProduct(
                    "P5", "Desk Lamp", 900.00));

            catalog.add(new FragileProduct(
                    "P6", "Ceramic Mug Set", 260.00, 20.00));
        }

        public List<Product> getCatalog() {
            return List.copyOf(catalog);
        }

        public Product findProduct(String productId) {

            if (productId == null) {
                throw new IllegalArgumentException(
                        "Product not found: null");
            }

            for (Product product : catalog) {

                if (product.getId().equalsIgnoreCase(productId.trim())) {
                    return product;
                }
            }

            throw new IllegalArgumentException(
                    "Product not found: " + productId.trim());
        }

        public Order createOrder(String customerName) {

            String orderId = "ORD-" + nextOrderNumber;

            Order order = new Order(orderId, customerName);

            orders.add(order);

            nextOrderNumber++;

            return order;
        }

        public Order findOrder(String orderId) {

            if (orderId == null) {
                throw new IllegalArgumentException(
                        "Order not found: null");
            }

            for (Order order : orders) {

                if (order.getOrderId().equalsIgnoreCase(orderId.trim())) {
                    return order;
                }
            }

            throw new IllegalArgumentException(
                    "Order not found: " + orderId.trim());
        }

        public List<Order> getAllOrders() {
            return List.copyOf(orders);
        }
    }

