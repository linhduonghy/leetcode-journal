package _2567_Minimum_Score_by_Changing_Two_Elements;

import java.util.Arrays;

public class Solution {

    public int minimizeSum(int[] nums) {

        int n = nums.length;

        if (n == 3) {
            return 0;
        }

        Arrays.sort(nums);

        return Math.min(nums[n - 1] - nums[2], Math.min(nums[n - 3] - nums[0], nums[n - 2] - nums[1]));


    }
}