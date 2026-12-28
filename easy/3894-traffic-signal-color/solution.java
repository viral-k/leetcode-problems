/**
 * 3894. Traffic Signal Color
 * Time: O(1)
 * Space: O(1)
 */
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid"; // 1..29 and 91 and up match no rule
    }
}
