package _3619_Count_Islands_With_Total_Value_Divisible_by_K;

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int countIslands(int[][] grid, int k) {

        int cnt = 0;
        int m = grid.length, n = grid[0].length;
        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] > 0 && !visited[i][j]) {

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i, j});
                    visited[i][j] = true;
                    long sum = grid[i][j];
                    while (!q.isEmpty()) {

                        int[] ds = q.poll();
                        int u = ds[0], v = ds[1];
                        for (int i1 = 0; i1 < 4; ++i1) {
                            int u1 = u + dx[i1];
                            int v1 = v + dy[i1];

                            if (u1 >= 0 && u1 < m && v1 >= 0 && v1 < n &&
                                    grid[u1][v1] > 0 && !visited[u1][v1]) {
                                visited[u1][v1] = true;
                                sum += grid[u1][v1];
                                q.offer(new int[]{u1, v1});
                            }
                        }
                    }

                    if (sum % k == 0) {
                        cnt += 1;
                    }
                }
            }
        }

        return cnt;
    }
}
