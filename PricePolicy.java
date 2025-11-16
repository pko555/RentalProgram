public interface PricePolicy {
    double calculatePrice(double dailyPrice, int days);


    class Standard implements PricePolicy {
        public double calculatePrice(double dailyPrice, int days) {
            if (days < 1) days = 1;
            return dailyPrice * days;
        }
    }


    class Student implements PricePolicy {
        public double calculatePrice(double dailyPrice, int days) {
            if (days < 1) days = 1;
            return dailyPrice * days * 0.80;
        }
    }

    
    class Premium implements PricePolicy {
        public double calculatePrice(double dailyPrice, int days) {
            if (days < 1) days = 1;
            return dailyPrice * days * 0.90;
        }
    }
}
