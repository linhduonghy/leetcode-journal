package _462_Minimum_Moves_to_Equal_Array_Elements_II;

import java.util.*;

// 462. Minimum Moves to Equal Array Elements II
class Solution {
    public int minMoves2(int[] nums) {

        int n = nums.length;
        if (n == 1) {
            return 0;
        }

        Arrays.sort(nums);

        int median = n / 2;
        int res = 0;
        for (int i = 0; i <= median; i++) {
            res += nums[median] - nums[i];
        }

        for (int i = median + 1; i < n; i++) {
            res += nums[i] - nums[median];
        }

        return res;
    }
}