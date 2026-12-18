public class CashOnDelivery implements PaymentMethod{


        public CashOnDelivery() {

        }

        @Override
        public String getName() {
            return "Cash on Delivery";
        }

        @Override
        public double calculateFee(double orderTotal) {
            return 25.00;
        }

        @Override
        public boolean pay(double amount) {

            if (amount <= 5000.00) {
                return true;
            }

            return false;
        }
    }

