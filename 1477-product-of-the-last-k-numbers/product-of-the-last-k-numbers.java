class ProductOfNumbers {
    ArrayList<Integer> li=new ArrayList<>();
   
    public ProductOfNumbers() {
   
    }
    
    public void add(int num) {
        li.add(num);
    }
    
    public int getProduct(int k) {
        int product=1;
        int n=li.size();
        for(int i=n-1; i>=n-k; i-- ){
            product*=li.get(i);

        }
        return product;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */