
import java.util.HashMap;

class Cashier {
    int count = 0;
    HashMap<Integer, Integer> map;
    int n;
    int dis;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }

        this.n = n;
        this.dis = discount;
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double total = 0.0;

        for (int i = 0; i < amount.length; i++) {
            total += amount[i] * map.get(product[i]);
        }

        if (count % n == 0) {
            total *= (100.0 - dis) / 100;
        }

        return total;
    }
}
