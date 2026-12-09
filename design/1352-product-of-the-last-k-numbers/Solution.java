import java.util.ArrayList;
import java.util.List;

// Time: O(1) per add and getProduct — append to / read from the prefix-product list
// Space: O(n) — one prefix product per number added since the last 0
class ProductOfNumbers {
    private List<Integer> prefixProducts;

    public ProductOfNumbers() {
        prefixProducts = new ArrayList<>();
        prefixProducts.add(1);
    }
    
    public void add(int num) {
        if (num == 0) {
            prefixProducts.clear();
            prefixProducts.add(1);
        } else {
            int lastProduct = prefixProducts.get(prefixProducts.size() - 1);
            prefixProducts.add(lastProduct * num);
        }
    }
    
    public int getProduct(int k) {
        int n = prefixProducts.size();
        // If k >= n, a 0 was encountered within the last k elements
        if (k >= n) {
            return 0;
        }
        // Divide total running product by the product k steps prior
        return prefixProducts.get(n - 1) / prefixProducts.get(n - 1 - k);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
