package _3934_Smallest_Unique_Subarray;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {

    int BASE = 31;
    int MOD = (int) (1e9 + 7);

    int[] nums;
    int n;

    public int smallestUniqueSubarray(int[] nums) {

        this.nums = nums;
        this.n = nums.length;

        int l = 1, r = n - 1;

        int ans = n;
        while (l <= r) {
            int mid = (l + r) / 2;
            boolean can = canUniqueSubarray(mid);
            if (can) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;

    }

    private boolean canUniqueSubarray(int windowSize) {
        Map<Long, Integer> hashes = new HashMap<>();
        long highestPow = 1L;
        int[] cnt = new int[n + 1];

        for (int i = 0; i < windowSize - 1; i++) {
            highestPow = (highestPow * BASE) % MOD;
        }

        long hash = 0L;
        for (int i = 0; i < windowSize; i++) {
            hash = (hash * BASE + nums[i]) % MOD;
        }

        hashes.put(hash, 1);
        cnt[1] = 1;
        for (int i = 1; i <= n - windowSize; i++) {

            long outgoing = (nums[i - 1] * highestPow) % MOD;

            hash = (hash - outgoing) % MOD;
            if (hash < 0) {
                hash += MOD;
            }

            hash = (hash * BASE + nums[i + windowSize - 1]) % MOD;

            int cur = hashes.getOrDefault(hash, 0);
            cnt[cur]--;
            cnt[cur + 1]++;
            hashes.put(hash, cur + 1);

        }

        return cnt[1] > 0;

    }
}