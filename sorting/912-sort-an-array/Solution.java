// LeetCode 912. Sort an Array
//
// Given an array of integers nums, sort the array in ascending order and return it.
// You must solve the problem without using any built-in functions in O(n log n) time
// complexity and with the smallest space complexity possible.
//
// Constraints: 1 <= nums.length <= 5 * 10^4; -5 * 10^4 <= nums[i] <= 5 * 10^4.
//
// Approach: ?
// Time: O(?)
// Space: O(?)
import java.util.Arrays;

public class Solution {
    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;

        // Find the range
        int min = nums[0];
        int max = nums[0];
        for (int j = 0; j < n; j++) {
            if (nums[j] < min) min = nums[j];
            if (nums[j] > max) max = nums[j];
        }

        int k = max - min;

        // Shift so every value is in 0..k
        int[] A = new int[n];
        for (int j = 0; j < n; j++) {
            A[j] = nums[j] - min;
        }

        int[] B = new int[n];
        int[] C = new int[k + 1];

        for (int j = 0; j < n; j++) {
            int x = A[j];
            C[x]++;
        }

        for (int i = 1; i <= k; i++) {
            C[i] += C[i - 1];
        }

        for (int j = n - 1; j >= 0; j--) {
            int x = A[j];
            int pos = C[x];
            B[pos - 1] = x;
            C[x] = pos - 1;
        }

        for (int j = 0; j < n; j++) {
            B[j] += min;
        }

        return B;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] inputs = {
            {5, 2, 3, 1},              // LeetCode example 1
            {5, 1, 1, 2, 0, 0},        // LeetCode example 2: duplicates
            {7},                       // single element
            {1, 2, 3, 4, 5},           // already sorted
            {5, 4, 3, 2, 1},           // reverse sorted: naive quicksort worst case
            {2, 2, 2, 2, 2},           // all equal: naive partition worst case
            {-3, 0, -50000, 50000, 3}, // negatives + constraint bounds
        };

        int passed = 0;
        for (int[] input : inputs) {
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] got = s.sortArray(input.clone());
            boolean ok = Arrays.equals(got, expected);
            if (ok) passed++;
            System.out.printf("%-4s %s -> %s (expected %s)%n",
                    ok ? "ok" : "FAIL", Arrays.toString(input), Arrays.toString(got), Arrays.toString(expected));
        }
        System.out.printf("%n%d/%d passed%n", passed, inputs.length);
    }
}
