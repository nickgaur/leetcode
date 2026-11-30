class Cashier {
    int n;
    int discount;
    HashMap<Integer, Integer> map = new HashMap<>();
    int customerNumber;
    double mod = 0.00001;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.customerNumber = 0;
        this.n = n;
        this.discount = discount;
        for(int i= 0; i < products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerNumber++;
            double bill = 0.0;
            for(int i = 0; i < amount.length; i++){
                bill = bill + (double)(map.get(product[i]) * amount[i]);
            }
        if(customerNumber %  n == 0){
            return (bill * ((double)(100 - discount) / 100));
        }
        return bill;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */