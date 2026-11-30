class Cashier {
    int n, discount, custCount;
    Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        custCount=0;

        priceMap = new HashMap<>();

        for(int i=0; i<products.length; i++){
            priceMap.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        custCount++;
        double total = 0;

        for(int i=0; i<product.length; i++){
            total += (double)priceMap.get(product[i]) * amount[i];
        }

        if(custCount % n == 0){
            total = total* (100 - discount)/100;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */