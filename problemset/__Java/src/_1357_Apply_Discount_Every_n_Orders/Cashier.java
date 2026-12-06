package _1357_Apply_Discount_Every_n_Orders;

class Cashier {

    int n;
    int discount;
    int[] products;
    int[] prices;
    int customerCount;

    int[] productPrice;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;

        this.productPrice = new int[201];
        int np = products.length;

        for (int i = 0; i < np; ++i) {
            productPrice[products[i]] = prices[i];
        }

    }

    public double getBill(int[] product, int[] amount) {

        double price = 0.0;
        int np = product.length;

        for (int i = 0; i < np; ++i) {
            price += productPrice[product[i]] * amount[i];
        }

        this.customerCount++;
        if (this.customerCount == n) {
            this.customerCount = 0;
            return (price * (100 - this.discount)) / 100;
        }

        return price;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */