package _3693_Climbing_Stairs_II;

class Solution {
    public int climbStairs(int n, int[] costs) {

        if (n == 1) {
            return costs[0] + 1;
        }

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = costs[0] + 1;
        dp[2] = costs[1] + Math.min(dp[0] + 4, dp[1] + 1);

        for (int i = 3; i <= n; ++i) {
            dp[i] = costs[i - 1] + Math.min(dp[i - 1] + 1, Math.min(dp[i - 2] + 4, dp[i - 3] + 9));
        }


        return dp[n];
    }
}