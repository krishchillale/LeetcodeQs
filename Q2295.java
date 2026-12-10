public class Q2295 {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int [] hash = new int [1000001];
        for(int i=0;i<n;i++){
            hash[nums[i]]=i;
        }
        for(int i=0;i<m;i++){
            int old = operations[i][0];
            int kew = operations[i][1];
            int index = hash[old];
            nums[index]=kew;
            hash[kew]=index;
        }
        return nums;
    }
}
