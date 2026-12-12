import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // Holds the last k elements seen, i.e. candidates within distance k of nums[i]
        Set<Integer> window = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            // If current element is already in the window, we have found a match
            if (window.contains(nums[i])) {
                return true;
            }

            window.add(nums[i]);

            // Shrink the window so it never holds more than k elements
            if (window.size() > k) {
                window.remove(nums[i - k]);
            }
        }

        return false;
    }
}
