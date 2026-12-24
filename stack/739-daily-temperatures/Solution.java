// LeetCode 739. Daily Temperatures
//
// Given an array of daily temperatures, return an array answer such that answer[i]
// is the number of days you have to wait after the ith day to get a warmer
// temperature. If there is no future day for which this is possible, answer[i] == 0.
//
// Constraints: 1 <= temperatures.length <= 10^5; 30 <= temperatures[i] <= 100.
//
// Approach: Use a monotonically decreasing stack to store the indices of the temperatures.
// The stack will store the indices in decreasing temperature order from bottom to top.
// When a new temperature is greater than the temperature at the top of the stack,
// we pop the top of the stack and calculate the number of days until the next warmer temperature.
// We then push the new temperature onto the stack.
//
// Time: O(n) as we iterate through the temperatures array once.
// Space: O(n) as we use a stack to store the indices of the temperatures.
import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // Idea of using a monotonically decreasing stack to store the indices of the temperatures

        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices in decreasing temp order from bottom to top

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        return answer;
    }
}
