package _1254_Number_of_Closed_Islands;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

class Solution {


    public int closedIsland(int[][] grid) {

        int[] dx = new int[]{0, 0, 1, -1};
        int[] dy = new int[]{-1, 1, 0, 0};

        int m = grid.length, n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0 && !visited[i][j]) {

                    boolean island = true;

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i, j});

                    while (!q.isEmpty()) {
                        int[] pt = q.poll();
                        int u = pt[0], v = pt[1];
                        visited[u][v] = true;

                        for (int k = 0; k < 4; ++k) {

                            int u1 = u + dx[k];
                            int v1 = v + dy[k];

                            if (u1 >= 0 && u1 < m && v1 >= 0 && v1 < n) {
                                if (grid[u1][v1] == 0 && !visited[u1][v1]) {
                                    q.offer(new int[]{u1, v1});
                                }
                            } else {
                                island = false;
                            }
                        }
                    }

                    if (island) {
                        cnt += 1;
                    }

                }
            }
        }

        return cnt;
    }

}
