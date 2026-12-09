// Time: O(n) — single scan for the substring "ba"
// Space: O(1)
// Every 'a' comes before every 'b' exactly when no 'b' is immediately followed by an 'a'.
public class Solution {
    public boolean checkString(String s) {
        return !s.contains("ba");
    }
}
