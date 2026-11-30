class Cashier {

    int cnt, n, discount;
    HashMap<Integer , Integer> map  ; 

    public Cashier(int n, int discount, int[] products, int[] prices) {
        cnt = 0 ; 
        this.n = n;
        this.discount = discount;
        map = new HashMap<>() ; 

        for(int i = 0 ; i < products.length ; i++){
            map.put(products[i] , prices[i]) ; 
        }

    }

    public double getBill(int[] product, int[] amount) {

        cnt++ ; 

        double res = 0.0 ; 

        for(int i = 0 ; i < product.length ; i++){
            res += (map.get(product[i]) * amount[i]) ; 
        }

        if(cnt % n == 0){
            res = res - (res * discount / 100.0); 
        }

        return res ; 

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */