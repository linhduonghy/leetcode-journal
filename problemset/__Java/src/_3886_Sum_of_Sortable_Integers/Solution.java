package _3886_Sum_of_Sortable_Integers;

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int sortableIntegers(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return 1;
        }

        Set<Integer> candidateK = new HashSet<>();

        for (int i = 1; i * i <= n; ++i) {
            if (n % i == 0) {
                candidateK.add(i);
                candidateK.add(n / i);
            }
        }

        int res = 0;
        for (int k : candidateK) {
            boolean ok = true;
            int prevMax = 0;

            for (int st = 0; st < n; st += k) {
                int minX = nums[st];
                int maxX = nums[st];
                int desc = 0;
                for (int i = st; i <= st + k - 1; ++i) {
                    int ni = i + 1;
                    if (i == st + k - 1) {
                        ni = i;
                    }
                    System.out.println(i + " " + ni);
                    if (nums[i] > nums[ni]) {
                        desc += 1;
                    }

                    if (nums[i] < minX) {
                        minX = nums[i];
                    }

                    if (nums[i] > maxX) {
                        maxX = nums[i];
                    }
                }

                if (desc > 1 || prevMax > minX) {
                    ok = false;
                    break;
                }

                prevMax = maxX;
            }

            if (ok) {
                res += k;
            }
        }
        return res;
    }
}
