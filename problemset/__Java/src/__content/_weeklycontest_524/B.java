package __content._weeklycontest_524;
public class B {

    public int[] lastVisitedCell(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        visited[0][0] = true;
        int[] initC = move(0, 0, grid[0][0]);
        int x = initC[0], y = initC[1];
        int px = 0, py = 0;
        while (!isEnd(visited, m, n, x, y)) {
            visited[x][y] = true;
            px = x; py = y;
            int[] nextC = move(x, y, grid[x][y]);
            x = nextC[0]; y = nextC[1];
        }
        return new int[]{px, py};
    }

    private boolean isEnd(boolean[][] visited, int m, int n, int x, int y) {
        return x < 0 || x >= m || y < 0 || y >= n || visited[x][y];
    }

    private int[] move(int x, int y, char c) {
        if (c == 'L') {
            return new int[]{x, y - 1};
        }
        if (c == 'R') {
            return new int[]{x, y + 1};
        }
        if (c == 'U') {
            return new int[]{x - 1, y};
        }
        return new int[]{x + 1, y};
    }

}
