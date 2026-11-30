// LeetCode 1791. Find Center of Star Graph
//
// An undirected star graph has n nodes labeled 1..n: one center node connected
// to every other node by exactly n - 1 edges. edges[i] = [u, v] is an edge.
// Return the center of the star graph.
//
// Constraints: 3 <= n <= 10^5; edges.length == n - 1; 1 <= u, v <= n; u != v;
//              the given edges represent a valid star graph.
//
// Approach 1 (commented out): degree counting, the center is the only node with degree n - 1
// Time: O(n), Space: O(n)
//
// Approach 2: the center appears in every edge, so it is the node shared by the first two edges
// Time: O(1), Space: O(1)
public class Solution {
    public int findCenter(int[][] edges) {
        // int n = edges.length + 1;
        // int[] degree = new int[n + 1];

        // for (int[] edge : edges) {
        //     degree[edge[0]]++;
        //     degree[edge[1]]++;
        // }

        // for (int i = 1; i <= n; i++) {
        //     if (degree[i] == edges.length) {
        //         return i;
        //     }
        // }

        // return -1;
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }

        return edges[0][1];
    }
}
