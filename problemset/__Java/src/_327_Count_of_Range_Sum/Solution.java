package _327_Count_of_Range_Sum;

// 327. Count of Range Sum
class Solution {

    int lower;
    int upper;
    int n;

    public int countRangeSum(int[] nums, int lower, int upper) {

        this.lower = lower;
        this.upper = upper;
        this.n = nums.length;

        long[] prefixSum = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        int[] count = new int[n + 1];

        mergeSort(prefixSum, 0, n, count);

        int res = 0;
        for (int i = 0; i <= n; ++i) {
            res += count[i];
        }

        return res;
    }

    private void mergeSort(long[] prefixSum, int st, int en, int[] count) {
        if (st >= en) {
            return;
        }

        int mid = (st + en) / 2;

        mergeSort(prefixSum, st, mid, count);
        mergeSort(prefixSum, mid + 1, en, count);

        merge(prefixSum, st, mid, en, count);

    }

    private void merge(long[] prefixSum, int st, int mid, int en, int[] count) {
        int n1 = mid - st + 1;
        int n2 = en - mid;

        long[] left = new long[n1];
        long[] right = new long[n2];

        System.arraycopy(prefixSum, st, left, 0, n1);
        System.arraycopy(prefixSum, mid + 1, right, 0, n2);

        int i = 0, j = 0;
        int cur = st;

        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                prefixSum[cur++] = left[i++];
            } else {
                prefixSum[cur++] = right[j++];
            }
        }

        while (i < n1) {
            prefixSum[cur++] = left[i++];
        }

        while (j < n2) {
            prefixSum[cur++] = right[j++];
        }

        int l = 0, r = 0;
        for (i = 0; i < n1; ++i) {

            long val = left[i];

            while (l < n2 && right[l] - val < lower) {
                l += 1;
            }

            while (r < n2 && right[r] - val <= upper) {
                r += 1;
            }

            count[i] += r - l;
        }
    }

}