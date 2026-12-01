import java.util.ArrayList;

public class Q1352 {
    class ProductOfNumbers {
        ArrayList<Integer> arr;
        public ProductOfNumbers() {
            arr = new ArrayList<>();
        }

        public void add(int num) {
            if(num==0){
                arr.add(0);
                for(int i=0;i<arr.size();i++){
                    arr.set(i,0);
                }
            }
            if(arr.isEmpty()){
                arr.add(num);
            }
            else{
                if(arr.get(arr.size()-1)==0){
                    arr.add(num);
                }
                else {
                    arr.add(arr.get(arr.size() - 1) * num);
                }
            }
        }

        public int getProduct(int k) {
            if(k==arr.size()){
                return arr.getLast();
            }
            if(arr.get(arr.size()-k)==0){
                return 0;
            }
            if(arr.get(arr.size()-k-1)==0){
                return arr.getLast();
            }
            return (arr.getLast()/arr.get(arr.size()-k-1));
        }
    }
}
