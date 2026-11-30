
class Cashier {

    int n;
    int discount;
    int count = 0;
    int[] price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        int maxProduct = 0;
        for (int p : products) {
            maxProduct = Math.max(maxProduct, p);
        }

        price = new int[maxProduct + 1];

        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) price[product[i]] * amount[i];
        }

        // Apply discount to every nth customer
        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}
