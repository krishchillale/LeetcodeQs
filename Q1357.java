import java.util.HashMap;

public class Q1357 {
    class Cashier {
         HashMap<Integer,Integer> table;
         int n;
         int discount;
          int count=0;
        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n=n;
            this.discount=discount;
            table = new HashMap<>();
            for(int i=0;i<products.length;i++){
                table.put(products[i],prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            count++;
            double total = (double)0;
            for(int i=0;i<product.length;i++){
                total+=(double)(amount[i])*(double)(table.get(product[i]));
            }
            if(count%this.n==0){
                total=total*((double)(100-discount)/(double)(100));
            }
            return total;
        }
    }
}
