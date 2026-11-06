package _3665_Twisted_Mirror_Path_Count;

class Solution {

    int M = 1000000007;

    public int uniquePaths(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int[][][][] targets = new int[m][n][2][2];

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int d = 0; d < 2; ++d) {
                    targets[i][j][d] = next(grid, m, n, i, j, d);
                }
            }
        }


        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int d = 0; d < 2; ++d) {
                    int[] nxt = targets[i][j][d];
                    if (nxt[0] < m && nxt[1] < n) {
                        dp[nxt[0]][nxt[1]] = (dp[nxt[0]][nxt[1]] + dp[i][j]) % M;
                    }
                }
            }
        }

        return dp[m - 1][n - 1];
    }

    private int[] next(int[][] grid, int m, int n, int i, int j, int d) {
        if (d == 0) {
            j++;
        } else {
            i++;
        }

        while (i < m && j < n && grid[i][j] != 0) {
            if (d == 0) {
                i++;
                d = 1;
            } else {
                j++;
                d = 0;
            }
        }
        return new int[]{i, j};
    }
}