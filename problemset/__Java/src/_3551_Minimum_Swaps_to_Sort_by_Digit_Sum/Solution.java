package _3551_Minimum_Swaps_to_Sort_by_Digit_Sum;

import java.util.*;

class Solution {

    static class DigitSum implements Comparable<DigitSum> {
        int digitSum;
        int num;

        public DigitSum(int digitSum, int num) {
            this.digitSum = digitSum;
            this.num = num;
        }

        @Override
        public int compareTo(DigitSum o) {
            if (digitSum < o.digitSum) {
                return -1;
            }

            if (digitSum == o.digitSum) {
                return num - o.num;
            }

            return 1;
        }
    }

    public int minSwaps(int[] nums) {

        int n = nums.length;
        List<DigitSum> ds = new ArrayList<>();
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            ds.add(new DigitSum(sumDigit(nums[i]), nums[i]));
            idx.put(nums[i], i);
        }

        Collections.sort(ds);

        int count = 0;
        for (int i = 0; i < n; ++i) {
            DigitSum dNum = ds.get(i);
            int pos = idx.get(dNum.num);
            if (pos == i) {
                continue;
            }

            swap(nums, i, pos, idx);
            count += 1;

        }

        return count;
    }

    private void swap(int[] nums, int i, int j, Map<Integer, Integer> idx) {
        idx.put(nums[i], j);
        idx.put(nums[j], i);
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
    private int sumDigit(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

}