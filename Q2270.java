public class Q2270 {
    public int waysToSplitArray(int[] nums) {
        long total=0;
        int n = nums.length;
        int count=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long sum=0;
        for(int i=0;i<n-1;i++){
            sum+=nums[i];
            total-=nums[i];
            if(sum>=total){
                count++;
            }
        }
        return count;
    }
}
