package _3420_Count_Non_Decreasing_Subarrays_After_K_Operations;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {

        int n = nums.length;

        Deque<Integer> dq = new ArrayDeque<>();

        long ans = 0;
        long cost = 0;

        for (int l = n - 1, r = n - 1; l >= 0; --l) {

            int num = nums[l];

            while (!dq.isEmpty() && nums[dq.peekLast()] < num) {
                int x = dq.pollLast();
                int y = dq.isEmpty() ? r + 1 : dq.peekLast();
                cost += (long) (y - x) * (num - nums[x]);
            }

            dq.offerLast(l);

            while (cost > k) {
                cost -= nums[dq.peekFirst()] - nums[r];
                if (dq.peekFirst() == r) {
                    dq.pollFirst();
                }
                r--;
            }

            ans += r - l + 1;

        }

        return ans;
    }
}