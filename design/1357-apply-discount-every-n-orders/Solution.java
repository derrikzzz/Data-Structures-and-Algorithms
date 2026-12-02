import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        this.priceMap = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.priceMap.put(products[i], prices[i]);
        }

        this.customerCount = 0;
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subTotal = 0;

        for (int i = 0; i < product.length; i++) {
            subTotal += (long) priceMap.get(product[i]) * amount[i];
        }

        if (applyDiscount(customerCount)) {
            return subTotal * ((100.0 - discount) / 100.0);
        }

        return subTotal;
    }

    private boolean applyDiscount(int customerCount) {
        // Apply discount if it is nth customer
        return customerCount % n == 0;
    }
}
