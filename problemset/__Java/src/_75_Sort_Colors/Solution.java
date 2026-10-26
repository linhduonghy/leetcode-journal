package _75_Sort_Colors;

class Solution {
    public void sortColors(int[] nums) {

        int left = 0, right = nums.length - 1, cur = 0;

        while (cur <= right) {
            if (nums[cur] == 0) {
                swap(nums, left, cur);
                left += 1;
                cur += 1;
            } else if (nums[cur] == 2) {
                swap(nums, cur, right);
                right -= 1;
            } else {
                cur += 1;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i]; nums[i] = nums[j]; nums[j] = tmp;
    }
}
