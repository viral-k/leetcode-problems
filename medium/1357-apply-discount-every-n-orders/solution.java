/**
 * 1357. Apply Discount Every n Orders
 * Time: O(m) to build, O(k) per getBill for k items
 * Space: O(1) beyond the input (price table of size 201)
 */
class Cashier {
    private final int n;
    private final int discount;
    // Product IDs are at most 200, so index prices by ID directly.
    private final int[] price = new int[201];
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        long bill = 0;
        for (int j = 0; j < product.length; j++) {
            bill += (long) amount[j] * price[product[j]];
        }
        count++;
        if (count == n) { // every n-th customer
            count = 0;
            return bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}
