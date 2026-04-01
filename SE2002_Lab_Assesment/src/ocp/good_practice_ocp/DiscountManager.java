public class DiscountManager {
    
    public double processDiscount(double price, DiscountStrategy strategy) {
        if (strategy == null) {
            return price; 
        }
        return strategy.apply(price);
    }
}