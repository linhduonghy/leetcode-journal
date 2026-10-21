package _219_Contains_Duplicate_II;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        int n = nums.length;
        Map<Integer, Integer> idx = new HashMap<>((int) (n * 2 * 0.75 + 1));

        for (int i = 0; i < n; ++i) {
            Integer prevIdx = idx.put(nums[i], i);
            if (prevIdx != null && i - prevIdx <= k) {
                return true;
            }
        }

        return false;

    }
}
