package _3963_Create_Grid_With_Exactly_One_Path;

import java.util.Arrays;

class Solution {

    public String[] createGrid(int m, int n) {
        String[] res = new String[m];
        for (int i = 0; i < m - 1; ++i) {
            char[] r = new char[n];
            r[0] = '.';
            for (int j = 1; j < n; ++j) {
                r[j] = '#';
            }
            res[i] = new String(r);
        }

        char[] r = new char[n];
        Arrays.fill(r, '.');
        res[m - 1] = new String(r);

        return res;
    }
}