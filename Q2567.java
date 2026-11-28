import java.util.Arrays;

public class Q2567 {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int first,sec,third;
        first=nums[n-2]-nums[1];
        sec=nums[n-1]-nums[2];
        third=nums[n-3]-nums[0];
        return Math.min(Math.min(first,sec),third);
    }
}
