class Cashier:
    """
    1357. Apply Discount Every n Orders
    Time: O(m) to build, O(k) per getBill for k items
    Space: O(1) beyond the input (price table of size 201)
    """

    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.n = n
        self.discount = discount
        self.count = 0
        # Product IDs are at most 200, so index prices by ID directly.
        self.price = [0] * 201
        for p, c in zip(products, prices):
            self.price[p] = c

    def getBill(self, product: list[int], amount: list[int]) -> float:
        bill = sum(a * self.price[p] for p, a in zip(product, amount))
        self.count += 1
        if self.count == self.n:  # every n-th customer
            self.count = 0
            return bill * (100 - self.discount) / 100
        return float(bill)
