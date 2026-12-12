public class Q3732 {
    public long maxProduct(int[] nums) {
        long ans;
        int first = -1, sec = -1,n = nums.length;
        for(int i=0;i<n;i++){
            int abs = Math.abs(nums[i]);
            if(first<abs){
                sec=first;
                first=abs;
            }
            else if(sec<abs){
                sec=abs;
            }
        }
        ans = 100000L*(long)sec*(long)first;
        return ans;
    }
}
