package com.example.athena;

class Solution {
    public int longestMonotonicSubarray(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return 1;
        }

        int max = 0;
        int cntInc = 1;
        int cntDec = 1;
        for (int i = 1; i < n; ++i) {
            if (nums[i] > nums[i - 1]) {
                cntInc++;
            } else {
                cntInc = 1;
            }

            if (nums[i] < nums[i - 1]) {
                cntDec++;
            } else {
                cntDec = 1;
            }
            max = Math.max(max, Math.max(cntInc, cntDec));
        }

        return max;
    }
}