package _1352_Product_of_the_Last_K_Numbers;

import java.util.ArrayList;
import java.util.List;

class ProductOfNumbers {

    List<Integer> products;
    int lastZero;

    public ProductOfNumbers() {
        products = new ArrayList<>();
        products.add(1);

        lastZero = -1;
    }

    public void add(int num) {
        int last = products.getLast();
        products.add(num * (last == 0 ? 1 : last));
        if (num == 0) {
            lastZero = products.size() - 1;
        }
    }

    public int getProduct(int k) {
        int n = products.size();
        if (n - 1 < k) {
            if (lastZero != -1) {
                return 0;
            }
            return products.get(n - 1);
        }

        int from = n - k;
        if (lastZero >= from) {
            return 0;
        }

        if (products.get(from - 1) == 0) {
            return products.get(n - 1);
        }

        return products.get(n - 1) / products.get(from - 1);
    }
}