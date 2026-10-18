package _2913_subarrays_distinct_element_sum_of_squares_i;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int res = 0;
        for (int i = 0; i < n; ++i) {
            res += 1;
            Set<Integer> distinctCount = new HashSet<>();
            distinctCount.add(nums.get(i));
            for (int j = i + 1; j < n; ++j) {
                distinctCount.add(nums.get(j));
                res += distinctCount.size() * distinctCount.size();
            }
        }
        return res;
    }
}