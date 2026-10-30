package _3882_Minimum_XOR_Path_in_a_Grid;

class Solution {

    // 6 7
    // 5 8

    // 0110 1011
    // 0101 1000  => max = 1111 (15)

    // dp[i][j][s] : s is possible XOR value to (i, j)
    // a xor b = c => b xor c = a

    // dp[0][0][g(0,0)] = 1
    // dp[i + 1][j][s] = dp[i][j][s xor g(i,j)]


    public int minCost(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int smax = findMaximumFullBitmask(grid, m, n);

        boolean[][][] dp = new boolean[m][n][smax + 1];

        dp[0][0][grid[0][0]] = true;

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
//                System.out.println("--- " + i + " " + j + " " + grid[i][j]);
                for (int c = 0; c <= smax; ++c) {
                    if (i + 1 < m && !dp[i + 1][j][c]) {
                        dp[i + 1][j][c] = dp[i][j][c ^ grid[i + 1][j]];
//                        System.out.println("1c: " + c + ", " + (c ^ grid[i + 1][j]) + ", dp: " + (dp[i + 1][j][c]));
                    }
                    if (j + 1 < n && !dp[i][j + 1][c]) {
                        dp[i][j + 1][c] = dp[i][j][c ^ grid[i][j + 1]];
//                        System.out.println("2c: " + c + ", " + (c ^ grid[i][j + 1]) + ", dp: " + (dp[i][j + 1][c]));

                    }
                }
            }
        }

        for (int k = 0; k <= smax; ++k) {
            if (dp[m - 1][n - 1][k]) {
                return k;
            }
        }
        return 0;
    }

    private int findMaximumFullBitmask(int[][] grid, int m, int n) {
        int mm = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mm < grid[i][j]) {
                    mm = grid[i][j];
                }
            }
        }
        return getFullBitmaskFast(mm);
    }

    public static int getFullBitmaskFast(int x) {
        x |= x >> 1;
        x |= x >> 2;
        x |= x >> 4;
        x |= x >> 8;
        x |= x >> 16;
        return x;
    }


}