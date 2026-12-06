import java.util.List;

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int minimumSum = Integer.MAX_VALUE;
        int n = nums.size();

        for (int len = l; len <= r; len++) {
            int currentSum = 0;

            // Build the initial window
            for (int i = 0; i < len; i++) {
                currentSum += nums.get(i);
            }

            if (currentSum > 0) {
                minimumSum = Math.min(currentSum, minimumSum);
            }

            for (int i = len; i < n; i++) {
                // Add incoming element and subtract outgoing element
                currentSum += nums.get(i) - nums.get(i - len);

                if (currentSum > 0) {
                    minimumSum = Math.min(currentSum, minimumSum);
                }
            }
        }

        return minimumSum == Integer.MAX_VALUE ? -1 : minimumSum;
    }
}
