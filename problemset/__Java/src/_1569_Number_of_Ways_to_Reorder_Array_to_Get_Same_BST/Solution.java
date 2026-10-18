package _1569_Number_of_Ways_to_Reorder_Array_to_Get_Same_BST;

import java.util.ArrayList;
import java.util.List;

class Solution {

    public static void main(String[] args) {
        System.out.println(new Solution().numOfWays(new int[]{3,4,5,1,2}));
    }
    static final int MOD = 1000000007;

    private long[][] C;
    public int numOfWays(int[] nums) {

        int n = nums.length;
        C = initC(n);

        List<Integer> numList = new ArrayList<>();
        for (int num : nums) {
            numList.add(num);
        }

        return ((int)solve(numList) - 1) % MOD;

    }

    private long solve(List<Integer> numList) {
        if (numList.size() <= 2) {
            return 1;
        }

        int root = numList.get(0);

        List<Integer> lowerNums = new ArrayList<>();
        List<Integer> greaterNums = new ArrayList<>();

        for (int i = 1; i < numList.size(); ++i) {
            int num = numList.get(i);
            if (num < root) {
                lowerNums.add(num);
            } else {
                greaterNums.add(num);
            }
        }

        long w1 = solve(lowerNums);
        long w2 = solve(greaterNums);

        long total = (C[lowerNums.size() + greaterNums.size()][lowerNums.size()] * w1) % MOD;

        return (total * w2) % MOD;

    }


    private static long[][] initC(int n) {
        long[][] c = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            c[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % MOD;
            }
        }
        return c;
    }
}

