package _3942_Minimum_Operations_to_Sort_a_Permutation;

class Solution {
    public int minOperations(int[] nums) {

        if (nums.length == 1) {
            return 0;
        }

        int n = nums.length;
        int asc = 1;
        int dsc = 1;
        int p = -1;

        for (int i = 1; i < n; ++i) {

            if (nums[i] == (nums[i - 1] + 1) % n) {
                asc += 1;
                if (nums[i] == 0) {
                    p = i;
                }
            }

            if ((nums[i] + 1) % n == nums[i - 1]) {
                dsc += 1;
                if (nums[i] == n - 1) {
                    p = i;
                }
            }

        }

        if (asc == n) {
            return nums[0] == 0 ? 0 : Math.min(p, n - p + 2);
        }

        if (dsc == n) {
            if (nums[n - 1] == 0) {
                return 1;
            }
            return Math.min(p + 1, 1 + n - p);
        }

        return -1;
    }
}