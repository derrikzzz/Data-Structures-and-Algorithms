// LeetCode 787. Cheapest Flights Within K Stops
//
// n cities labeled 0..n-1. flights[i] = [from, to, price] is a directed flight.
// Return the cheapest price from src to dst using at most k stops (so at most
// k + 1 flights), or -1 if no such route exists.
//
// Constraints: 1 <= n <= 100; 0 <= flights.length <= n * (n - 1) / 2;
//              from != to; 1 <= price <= 10^4; no duplicate flights;
//              0 <= src, dst, k < n; src != dst.
//
// Approach: Bellman-Ford limited to k + 1 rounds (round i = best cost using <= i flights)
// Time: O(k * E), k + 1 rounds each relaxing every flight once
// Space: O(n) for the prev and next cost arrays
import java.util.Arrays;

public class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = Arrays.copyOf(distance, n);
            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if (distance[from] != Integer.MAX_VALUE && temp[to] > distance[from] + price) {
                    temp[to] = distance[from] + price;
                }
            }
            distance = temp;
        }

        return distance[dst] == Integer.MAX_VALUE ? -1 : distance[dst];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][][] inputs = {
            {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}}, // LeetCode example 1
            {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}},                           // LeetCode example 2
            {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}},                           // LeetCode example 3: k = 0, direct only
            {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {0, 3, 100}},                    // relaxing in place chains 3 flights in one round (gives 3)
            {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {0, 2, 5}},                      // plain Dijkstra gives 3 but needs 2 stops
            {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}},                                 // reachable, but only with too many stops
            {{0, 1, 100}},                                                     // dst unreachable at all
            {{0, 1, 1}, {1, 0, 1}, {1, 2, 1}},                                 // cycle with large k: don't loop forever
            {{0, 1, 7}},                                                       // single direct flight
            {{0, 1, 5}, {1, 2, 5}, {0, 3, 2}, {3, 1, 2}, {1, 4, 1}, {4, 2, 1}}, // cheapest overall (6) needs 3 stops
        };
        int[] ns       = {4, 3, 3, 4, 4, 4, 3, 3, 2, 5};
        int[] srcs     = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] dsts     = {3, 2, 2, 3, 3, 3, 2, 2, 1, 2};
        int[] ks       = {1, 1, 0, 1, 1, 1, 1, 2, 0, 2};
        int[] expected = {700, 200, 500, 100, 6, -1, -1, 2, 7, 7};

        int passed = 0;
        for (int t = 0; t < inputs.length; t++) {
            int got = s.findCheapestPrice(ns[t], inputs[t], srcs[t], dsts[t], ks[t]);
            boolean ok = got == expected[t];
            if (ok) passed++;
            System.out.printf("%-4s n=%d flights=%s src=%d dst=%d k=%d -> %d (expected %d)%n", ok ? "ok" : "FAIL",
                    ns[t], Arrays.deepToString(inputs[t]), srcs[t], dsts[t], ks[t], got, expected[t]);
        }
        System.out.printf("%n%d/%d passed%n", passed, inputs.length);
    }
}
