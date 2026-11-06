package _3505_Minimum_Operations_to_Make_Elements_Within_K_Subarrays_Equal;

import java.util.*;

class Solution {

    public static void main(String[] args) {
        new Solution().minOperations(new int[]{-7, 7, 14, 19, 1, -8, -2, -10, -14}, 5, 1);
    }

    public long minOperations(int[] nums, int x, int k) {


        int n = nums.length;

        MedianFinder mf = new MedianFinder();
        long[] cost = new long[n - x + 1];

        for (int i = 0; i < x; i++) {
            mf.add(nums[i]);
        }

        for (int i = 0; i <= n - x; i++) {
            cost[i] = mf.getCost();

            if (i + x < n) {
                mf.remove(nums[i]);
                mf.add(nums[i + x]);
            }
        }

        long INF = (long) 1e18;
        long[][] dp = new long[k + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            dp[0][i] = 0;
        }
        for (int j = 1; j <= k; j++) {
            Arrays.fill(dp[j], INF);
        }

        for (int j = 1; j <= k; j++) {
            for (int i = 1; i <= n; i++) {
                dp[j][i] = dp[j][i - 1];

                if (i >= x && dp[j - 1][i - x] != INF) {
                    dp[j][i] = Math.min(dp[j][i], dp[j - 1][i - x] + cost[i - x]);
                }
            }
        }

        return dp[k][n];

    }


    class MedianFinder {

        PriorityQueue<Integer> smaller =
                new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> greater =
                new PriorityQueue<>();

        Map<Integer, Integer> delayed = new HashMap<>();

        int smallerSize = 0;
        int greaterSize = 0;

        long smallerSum = 0;
        long greaterSum = 0;

        public void add(int val) {
            if (smaller.isEmpty() || val <= smaller.peek()) {
                smaller.offer(val);
                smallerSize++;
                smallerSum += val;
            } else {
                greater.offer(val);
                greaterSize++;
                greaterSum += val;
            }

            rebalance();
        }

        public void remove(int val) {
            delayed.put(val, delayed.getOrDefault(val, 0) + 1);

            if (val <= smaller.peek()) {
                smallerSize--;
                smallerSum -= val;

                if (val == smaller.peek()) {
                    prune(smaller);
                }
            } else {
                greaterSize--;
                greaterSum -= val;

                if (val == greater.peek()) {
                    prune(greater);
                }
            }

            rebalance();
        }

        private void prune(PriorityQueue<Integer> heap) {
            while (!heap.isEmpty()) {
                int num = heap.peek();

                if (!delayed.containsKey(num)) {
                    break;
                }

                heap.poll();

                int count = delayed.get(num) - 1;

                if (count == 0) {
                    delayed.remove(num);
                } else {
                    delayed.put(num, count);
                }
            }
        }

        private void rebalance() {
            if (smallerSize > greaterSize + 1) {
                prune(smaller);

                int num = smaller.poll();
                greater.offer(num);

                smallerSize--;
                greaterSize++;

                smallerSum -= num;
                greaterSum += num;

                prune(smaller);
                prune(greater);

            } else if (smallerSize < greaterSize) {
                prune(greater);

                int num = greater.poll();
                smaller.offer(num);

                greaterSize--;
                smallerSize++;

                greaterSum -= num;
                smallerSum += num;

                prune(smaller);
                prune(greater);
            }
        }

        public double getMedian() {
            prune(smaller);
            prune(greater);

            if (smallerSize > greaterSize) {
                return smaller.peek();
            }

            return ((double) smaller.peek() + greater.peek()) / 2.0;
        }

        public long getCost() {
            long median = smaller.peek();

            return median * smallerSize - smallerSum
                    + greaterSum - median * greaterSize;
        }
    }

}