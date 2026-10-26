package _3644_Maximum_K_to_Sort_a_Permutation;


class Solution {
    public int sortPermutation(int[] nums) {
        int n = nums.length;
        int res = -1;
        int i = 0;

        for (; i < n; ++i) {
            if (nums[i] != i) {
                res = nums[i];
                break;
            }
        }

        if (res == -1) {
            return 0;
        }

        for (int j = i + 1; j < n; ++j) {
            if (j != nums[j]) {
                if (nums[j] == 0) {
                    return 0;
                }
                res = res & nums[i];
            }
        }
        return res;
    }
}
