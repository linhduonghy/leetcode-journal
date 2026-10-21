package _2089_Find_Target_Indices_After_Sorting_Array;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {

        int[] counter = new int[101];

        for (int num : nums) {
            counter[num] += 1;
        }

        if (counter[target] == 0) {
            return List.of();
        }

        int cnt = 0;
        for (int i = 1; i <= 100; i++) {
            if (i == target) {
                break;
            }
            cnt += counter[i];
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < counter[target]; ++i) {
            cnt += 1;
            res.add(cnt);
        }

        return res;

    }
}
