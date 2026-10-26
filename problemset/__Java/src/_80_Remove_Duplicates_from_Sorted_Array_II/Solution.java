package _80_Remove_Duplicates_from_Sorted_Array_II;


class Solution {
    public int removeDuplicates(int[] nums) {

        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int left = 1;
        int cnt = 1;
        for (int cur = 1; cur < n; ++cur) {
            if (nums[cur] == nums[cur - 1]) {
                cnt += 1;
            } else {
                cnt = 1;
            }
            if (cnt <= 2) {
                nums[left] = nums[cur];
                left += 1;
            }
        }
        return left;
    }

}

