class Cashier {
    int k;
    int dis;
    int cur;
    HashMap<Integer,Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        k = n;
        dis = discount;
        cur = 0;
        map = new HashMap<>();
        for(int i = 0; i < products.length; i++) map.put(products[i],prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        cur = (cur + 1) % k;
        double bill = 0;
        for(int i = 0; i < product.length; i++){
            double curBill = amount[i] * map.get(product[i]);
            bill += curBill;
        }
        if(cur == 0) bill = bill * ((100.0 - dis) / 100);
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */