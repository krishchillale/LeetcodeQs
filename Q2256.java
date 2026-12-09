public class Q2256 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long [] sum = new long [n];
        sum[0]=nums[0];
        for(int i=1;i<n;i++){
            sum[i]=nums[i]+sum[i-1];
        }
         long min  = Long.MAX_VALUE;
        int ind = -1;
        for(int i=0;i<n;i++){
            long sum1 = sum[i];
            long sum2 = sum[n-1]-sum[i];
            sum1/=i+1;
            if(i!=n-1) {
                sum2 /= n - i - 1;
            }
            long abs = Math.abs(sum1-sum2);
            if(min>abs){
                min=abs;
                ind=i;
            }
        }
        return ind;
    }
}
