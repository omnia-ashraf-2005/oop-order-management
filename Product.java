public abstract class Product {


        private String id;
        private String name;
        private double basePrice;

        public Product(String id, String name, double basePrice) {

            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("ID cannot be empty");
            }

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }

            if (basePrice <= 0) {
                throw new IllegalArgumentException("Base price must be greater than zero");
            }

            this.id = id;
            this.name = name;
            this.basePrice = basePrice;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getBasePrice() {
            return basePrice;
        }

        protected void validateQuantity(int quantity) {
            if (quantity < 1) {
                throw new IllegalArgumentException("Quantity must be at least 1");
            }
        }

        public abstract double calculateItemTotal(int quantity);

        public abstract String getPricingNote();
    }

