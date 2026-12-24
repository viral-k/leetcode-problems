/**
 * 319. Bulb Switcher
 * Time: O(1)
 * Space: O(1)
 */
class Solution {
    public int bulbSwitch(int n) {
        // Bulb k is toggled once per divisor of k, so it stays on only if k has
        // an odd number of divisors, i.e. k is a perfect square. Count squares <= n.
        // For n <= 10^9 the double square root never rounds up past the true floor.
        return (int) Math.sqrt(n);
    }
}
