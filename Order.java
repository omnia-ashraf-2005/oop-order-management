
    import java.util.ArrayList;
import java.util.List;

    public class Order {

        private String orderId;
        private String customerName;
        private List<OrderItem> items;

        private OrderStatus status;
        private String paymentMethodName;
        private double paymentFee;
        private double amountPaid;

        public Order(String orderId, String customerName) {

            if (customerName == null || customerName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Customer name cannot be empty");
            }

            this.orderId = orderId;
            this.customerName = customerName;
            this.items = new ArrayList<>();

            this.status = OrderStatus.PENDING;
            this.paymentMethodName = "";
            this.paymentFee = 0;
            this.amountPaid = 0;
        }

        public String getOrderId() {
            return orderId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public OrderStatus getStatus() {
            return status;
        }

        public String getPaymentMethodName() {
            return paymentMethodName;
        }

        public double getPaymentFee() {
            return paymentFee;
        }

        public double getAmountPaid() {
            return amountPaid;
        }

        public List<OrderItem> getItems() {
            return List.copyOf(items);
        }

        private void checkStatus(OrderStatus next) {

            if (!status.canMoveTo(next)) {
                throw new IllegalStateException(
                        "Cannot move order " + orderId +
                                " from " + status + " to " + next);
            }
        }

        public OrderItem addItem(Product product, int quantity) {

            if (status != OrderStatus.PENDING) {
                throw new IllegalStateException(
                        "Items can only be changed while the order is PENDING. Current status: "
                                + status);
            }

            if (product == null) {
                throw new IllegalArgumentException(
                        "Product cannot be null");
            }

            if (quantity < 1 || quantity > 50) {
                throw new IllegalArgumentException(
                        "Quantity must be between 1 and 50");
            }

            for (OrderItem item : items) {

                if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {

                    if (item.getQuantity() + quantity > 50) {
                        throw new IllegalArgumentException(
                                "Combined quantity cannot exceed 50");
                    }

                    item.increaseQuantity(quantity);

                    return item;
                }
            }

            OrderItem newItem = new OrderItem(product, quantity);

            items.add(newItem);

            return newItem;
        }

        public void removeItem(String productId) {

            if (status != OrderStatus.PENDING) {
                throw new IllegalStateException(
                        "Items can only be changed while the order is PENDING");
            }

            for (int i = 0; i < items.size(); i++) {

                if (items.get(i).getProduct().getId()
                        .equalsIgnoreCase(productId.trim())) {

                    items.remove(i);
                    return;
                }
            }

            throw new IllegalArgumentException(
                    "Product " + productId + " is not in order " + orderId);
        }

        public double calculateTotal() {

            double total = 0;

            for (OrderItem item : items) {
                total += item.getTotal();
            }

            return total;
        }

        public boolean pay(PaymentMethod method) {

            if (method == null) {
                throw new IllegalArgumentException(
                        "Payment method cannot be null");
            }

            checkStatus(OrderStatus.PAID);

            if (items.isEmpty()) {
                throw new IllegalStateException(
                        "Cannot pay for an empty order.");
            }

            double total = calculateTotal();

            double fee = method.calculateFee(total);

            double amount = total + fee;

            if (method.pay(amount)) {

                paymentMethodName = method.getName();
                paymentFee = fee;
                amountPaid = amount;

                status = OrderStatus.PAID;

                return true;
            }

            return false;
        }

        public void ship() {

            checkStatus(OrderStatus.SHIPPED);

            status = OrderStatus.SHIPPED;
        }

        public void deliver() {

            checkStatus(OrderStatus.DELIVERED);

            status = OrderStatus.DELIVERED;
        }

        public double cancel() {

            checkStatus(OrderStatus.CANCELLED);

            double refund = 0;

            if (status == OrderStatus.PAID) {
                refund = calculateTotal();
            }

            status = OrderStatus.CANCELLED;

            return refund;
        }
    }

