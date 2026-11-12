package _1267_Count_Servers_that_Communicate;

class Solution {
    public int countServers(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int res = 0;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; ++i) {

            int cnt1 = 0;
            int fx = -1, fy = -1;

            for (int j = 0; j < n; ++j) {

                if (grid[i][j] == 1) {
                    if (cnt1 == 0) {
                        fx = i; fy = j;
                    } else {
                        visited[i][j] = true;
                    }

                    cnt1 += 1;
                }
            }

            if (cnt1 > 1) {
                visited[fx][fy] = true;
                res += cnt1;
            }
        }

        for (int j = 0; j < n; ++j) {

            int cnt1 = 0;
            int cnt = 0;

            for (int i = 0; i < m; ++i) {

                if (grid[i][j] == 1) {
                    if (!visited[i][j]) {
                        cnt += 1;
                    }

                    cnt1 += 1;
                }
            }

            if (cnt1 > 1) {
                res += cnt;
            }
        }


        return res;
    }
}