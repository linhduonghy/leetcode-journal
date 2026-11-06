package _4013_Count_Subarrays_With_Even_Odd_Ratio_II;

import java.util.Arrays;

// 4013. Count Subarrays With Even Odd Ratio II
class
Solution {

    // can use modified merge sort
    public long countRatioSubarrays(int[] nums, int a, int b) {

        int n = nums.length;

        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0] % 2 == 0 ? -b : a;

        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + (nums[i] % 2 == 0 ? -b : a);
        }

        int[] compressedPrefixSum = compressArray(prefixSum, n);

        int maxVal = Arrays.stream(compressedPrefixSum).max().getAsInt();

        SegmentTree sg = new SegmentTree(maxVal + 1);

        long res = 0;
        for (int i = 0; i < n; ++i) {
            int val = compressedPrefixSum[i];
            int count = sg.get(0, val);
            sg.add(val, 1);

            res += count;

            if (prefixSum[i] >= 0) {
                res += 1;
            }
        }

        return res;
    }

    private int[] compressArray(long[] prefixSum, int n) {


        long[] sortedArr = prefixSum.clone();

        Arrays.sort(sortedArr);
        int[] compressed = new int[n];
        for (int i = 0; i < n; i++) {
            int pos = Arrays.binarySearch(sortedArr, prefixSum[i]);
            compressed[i] = pos;
        }

        return compressed;
    }


    static class SegmentTree {

        int n;
        int[] tree;

        public SegmentTree(int n) {
            this.n = n;
            this.tree = new int[4 * n];
        }

        void add(int idx, int val) {
            update(1, 0, n - 1, idx, val);
        }

        int get(int L, int R) {
            return query(1, 0, n - 1, L, R);
        }

        private void update(int node, int st, int en, int idx, int val) {
            if (st == en) {
                tree[node] += val;
                return;
            }

            int mid = (st + en) / 2;

            if (idx <= mid) {
                update(2 * node, st, mid, idx, val);
            } else {
                update(2 * node + 1, mid + 1, en, idx, val);
            }

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        private int query(int node, int st, int en, int left, int right) {
            if (st > right || left > en) {
                return 0;
            }

            if (left <= st && en <= right) {
                return tree[node];
            }

            int mid = (st + en) / 2;

            return query(2 * node, st, mid, left, right) + query(2 * node + 1, mid + 1, en, left, right);
        }

    }
}