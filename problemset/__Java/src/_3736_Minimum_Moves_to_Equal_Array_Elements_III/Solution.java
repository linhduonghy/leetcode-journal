package _3736_Minimum_Moves_to_Equal_Array_Elements_III;

class Solution {
    public int minMoves(int[] nums) {
        int ma = nums[0];
        int n = nums.length;

        for (int i = 1; i < n; i++) {
            if (nums[i] > ma) {
                ma = nums[i];
            }
        }

        int res = 0;
        for (int num : nums) {
            res += ma - num;
        }

        return res;
    }
}