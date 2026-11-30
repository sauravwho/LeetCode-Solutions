class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceMap;
    private int customerCount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new int[201];
        for (int i = 0; i <products.length; i++) {
            this.priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0.0;
        for (int i =0; i < product.length; i++) {
            total += priceMap[product[i]]*amount[i];
        }        
        if (customerCount%n==0) {
            total *=(100-discount)/100.0;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */