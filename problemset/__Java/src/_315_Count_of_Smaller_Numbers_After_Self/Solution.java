package _315_Count_of_Smaller_Numbers_After_Self;

import java.util.ArrayList;
import java.util.List;

// 315. Count of Smaller Numbers After Self
class Solution {

    class Pair {
        int val;
        int index;

        public Pair(int val, int index) {
            this.val = val;
            this.index = index;
        }

        public String toString() {
            return "" + val;
        }
    }

    public List<Integer> countSmaller(int[] nums) {

        int n = nums.length;
        Pair[] ps = new Pair[n];
        for (int i = 0; i < n; i++) {
            ps[i] = (new Pair(nums[i], i));
        }

        List<Integer> res = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            res.add(0);
        }
        mergeSort(ps, 0, n - 1, res);

        return res;
    }

    private Pair[] mergeSort(Pair[] ps, int st, int en, List<Integer> count) {

        if (st == en) {
            return new Pair[]{ps[st]};
        }

        int mid = (st + en) / 2;

        Pair[] left = mergeSort(ps, st, mid, count);
        Pair[] right = mergeSort(ps, mid + 1, en, count);

//        System.out.println(st + " " + en + " " + Arrays.toString(ps) + " " + Arrays.toString(left) + " " + Arrays.toString(right));
        int nleft = left.length;
        int nright = right.length;

        Pair[] merge = new Pair[nleft + nright];
        int i = 0;
        int j = 0;
        int cur = 0;
        int smallerCount = 0;
        while (i < nleft && j < nright) {
            if (left[i].val > right[j].val) {
                smallerCount++;
                merge[cur++] = right[j++];
            } else {
                count.set(left[i].index, count.get(left[i].index) + smallerCount);
                merge[cur++] = left[i++];
            }
        }

        while (i < nleft) {
            count.set(left[i].index, count.get(left[i].index) + smallerCount);
            merge[cur++] = left[i++];
        }

        while (j < nright) {
            merge[cur++] = right[j++];
        }

        return merge;
    }
}