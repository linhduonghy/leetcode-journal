package _453_Minimum_Moves_to_Equal_Array_Elements;

import java.util.Arrays;
import java.util.Collections;

class Solution {
    public int minMoves(int[] nums) {

        int n = nums.length;
        if (n == 1) {
            return 0;
        }

        int minv = nums[0];
        for (int i = 1; i < n; ++i) {
            if (minv > nums[i]) {
                minv = nums[i];
            }
        }

        int res = 0;
        for (int i = 0; i < n; ++i) {
            res += nums[i] - minv;
        }

        return res;
    }
}