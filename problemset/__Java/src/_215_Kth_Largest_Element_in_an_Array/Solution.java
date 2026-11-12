package _215_Kth_Largest_Element_in_an_Array;

import java.util.Random;

class Solution {

    private final Random random = new Random();

    public int findKthLargest(int[] nums, int k) {
        return quickSelectV2(nums, 0, nums.length - 1, nums.length - k);
    }

    int quickSelectV2(int[] nums, int left, int right, int k) {
        if (left >= right) {
            return nums[left];
        }

        int pivotVal = medianOfThree(nums, left, right);

        int lt = left, gt = right, cur = left;

        while (cur <= gt) {
            if (nums[cur] < pivotVal) {
                swap(nums, cur++, lt++);
            } else if (nums[cur] > pivotVal) {
                swap(nums, cur, gt--);
            } else {
                cur++;
            }
        }

        if (k >= lt && k <= gt) {
            return pivotVal;
        } else if (k < lt) {
            return quickSelectV2(nums, left, lt - 1, k);
        } else {
            return quickSelectV2(nums, gt + 1, right, k);
        }

    }

    int medianOfThree(int[] nums, int left, int right) {
        int mid = (left) + (right - left) / 2;

        if (nums[left] > nums[mid]) {
            swap(nums, left, mid);
        }

        if (nums[left] > nums[right]) {
            swap(nums, left, right);
        }

        if (nums[mid] > nums[right]) {
            swap(nums, mid, right);
        }

        return nums[mid];
    }
    int quickSelect(int[] nums, int left, int right, int k) {
        int pivot = partition(nums, left, right);

        if (pivot == k) {
            return nums[pivot];
        } else if (k < pivot) {
            return quickSelect(nums, left, pivot - 1, k);
        } else {
            return quickSelect(nums, pivot + 1, right, k);
        }
    }

    int partition(int[] nums, int left, int right) {
        int pivot = left + random.nextInt(right - left + 1);
        int pivotVal = nums[pivot];

        swap(nums, pivot, right);

        int cur = left;

        for (int i = left; i < right; ++i) {
            if (nums[i] < pivotVal) {
                swap(nums, cur, i);
                cur++;
            }
        }

        swap(nums, cur, right);

        return cur;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}