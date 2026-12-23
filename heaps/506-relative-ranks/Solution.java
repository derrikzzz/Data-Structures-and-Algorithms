// LeetCode 506. Relative Ranks
//
// Given the unique scores of n athletes, return each athlete's rank: the top three
// get "Gold Medal", "Silver Medal" and "Bronze Medal", and the rest get their
// placement number as a string.
//
// Constraints: 1 <= n <= 10^4; 0 <= score[i] <= 10^6; all values in score are unique.
//
// Approach: Max-heap of indices ordered by score, polled in placement order
// Time: O(N log N) — N offers and N polls, each O(log N)
// Space: O(N) — heap and result array
import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(score[b], score[a]));


        for (int i = 0; i < n; i++) {
            maxHeap.offer(i);
        }

        String[] result = new String[n];
        int place = 1;

        while (!maxHeap.isEmpty()) {
            int idx = maxHeap.poll();
            if (place == 1) {
                result[idx] = "Gold Medal";
            } else if (place == 2) {
                result[idx] = "Silver Medal";
            } else if (place == 3) {
                result[idx] = "Bronze Medal";
            } else {
                result[idx] = String.valueOf(place);
            }

            place++;
        }

        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] inputs = {
            {5, 4, 3, 2, 1},   // LeetCode example 1: already descending
            {10, 3, 8, 9, 4},  // LeetCode example 2
            {7},               // single athlete
            {1, 2},            // two athletes, ascending
            {0, 1000000, 500}, // constraint bounds
        };
        String[][] expecteds = {
            {"Gold Medal", "Silver Medal", "Bronze Medal", "4", "5"},
            {"Gold Medal", "5", "Bronze Medal", "Silver Medal", "4"},
            {"Gold Medal"},
            {"Silver Medal", "Gold Medal"},
            {"Bronze Medal", "Gold Medal", "Silver Medal"},
        };

        int passed = 0;
        for (int t = 0; t < inputs.length; t++) {
            String[] got = s.findRelativeRanks(inputs[t].clone());
            boolean ok = Arrays.equals(got, expecteds[t]);
            if (ok) passed++;
            System.out.printf("%-4s %s -> %s (expected %s)%n",
                    ok ? "ok" : "FAIL", Arrays.toString(inputs[t]), Arrays.toString(got), Arrays.toString(expecteds[t]));
        }
        System.out.printf("%n%d/%d passed%n", passed, inputs.length);
    }
}
