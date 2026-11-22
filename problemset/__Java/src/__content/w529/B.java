package __content.w529;

public class B {
    class Solution {
        public long minCost(int[] nums) {

            long ans = Long.MAX_VALUE;

            int n = nums.length;

            int[] prev = new int[n];
            int[] nxt = new int[n];

            for (int i = 0; i < n; ++i) {
                prev[i] = i;
                nxt[i] = i;
            }

            for (int i = 1; i < n; ++i) {
                if (nums[i] == nums[i - 1]) {
                    prev[i] = prev[i - 1];
                }
            }

            for (int i = n - 2; i >= 0; --i) {
                if (nums[i] == nums[i + 1]) {
                    nxt[i] = nxt[i + 1];
                }
            }

            for (int i = 1; i < n - 1; ++i) {

                int r = nxt[i];

                long cost = 0;
                if (prev[i] != 0) {
                    cost += (long) prev[i] * nums[i];
                }

                if (nxt[r] != n - 1) {
                    cost += (long) (n - nxt[i] - 1) * nums[i];
                }

                ans = Math.min(ans, cost);

            }
            return ans;
        }
    }
}
