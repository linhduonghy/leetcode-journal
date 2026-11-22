package __content.bi196;

import java.util.Arrays;

public class C {


    class Solution {
        public int minOperations(int[] nums) {
            int n = nums.length;
            if (n < 3) {
                return -1;
            }

            int maxVal = 0;
            for (int val : nums) {
                if (val > maxVal) {
                    maxVal = val;
                }
            }

            int hi = maxVal + n;
            final int INF = Integer.MAX_VALUE;

            // leftDp[i][v]: min cost to make nums[0..i] strictly increasing with a[i] = v
            int[][] leftDp = new int[n][hi + 1];
            for (int v = 1; v <= hi; v++) {
                leftDp[0][v] = Math.abs(nums[0] - v);
            }

            for (int i = 1; i < n; i++) {
                int[] prefMin = new int[hi + 1];
                Arrays.fill(prefMin, INF);
                int curMin = INF;
                for (int u = i; u <= hi; u++) {
                    if (leftDp[i - 1][u] < curMin) {
                        curMin = leftDp[i - 1][u];
                    }
                    prefMin[u] = curMin;
                }

                for (int v = i + 1; v <= hi; v++) {
                    leftDp[i][v] = prefMin[v - 1] + Math.abs(nums[i] - v);
                }
            }

            // rightDp[j][v]: min cost to make nums[j..n-1] strictly decreasing with a[j] = v
            int[][] rightDp = new int[n][hi + 1];
            for (int w = 1; w <= hi; w++) {
                rightDp[n - 1][w] = Math.abs(nums[n - 1] - w);
            }

            for (int j = n - 2; j >= 0; j--) {
                int[] prefMin = new int[hi + 1];
                Arrays.fill(prefMin, INF);
                int curMin = INF;
                int minW = Math.max(1, n - j - 1);
                for (int w = minW; w <= hi; w++) {
                    if (rightDp[j + 1][w] < curMin) {
                        curMin = rightDp[j + 1][w];
                    }
                    prefMin[w] = curMin;
                }

                int minV = Math.max(2, n - j);
                for (int v = minV; v <= hi; v++) {
                    rightDp[j][v] = prefMin[v - 1] + Math.abs(nums[j] - v);
                }
            }

            int ans = INF;
            for (int p = 1; p < n - 1; p++) {
                int minPeakV = Math.max(p + 1, n - p);
                for (int v = minPeakV; v <= hi; v++) {
                    int total = leftDp[p][v] + rightDp[p][v] - Math.abs(nums[p] - v);
                    if (total < ans) {
                        ans = total;
                    }
                }
            }

            return ans;
        }
    }

}
