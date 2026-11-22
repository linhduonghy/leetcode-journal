package _3364_Minimum_Positive_Sum_Subarray;

import java.util.List;

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int[] sum = new int[n + 1];

        for (int i = 0; i < n; ++i) {
            sum[i + 1] = sum[i] + nums.get(i);
        }

        int ans = (int) 1e5;
        for (int i = l; i <= n; ++i) {
            for (int len = l; len <= r; ++len) {
                if (i >= len && sum[i] > sum[i - len]) {
                    ans = Math.min(ans, sum[i] - sum[i - len]);
                }
            }
        }

        return ans == 1e5 ? -1 : ans;
    }
}