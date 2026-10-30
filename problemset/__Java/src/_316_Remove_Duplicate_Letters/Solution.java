package _316_Remove_Duplicate_Letters;

import java.util.Arrays;

class Solution {

    public String removeDuplicateLetters(String s) {

        int n = s.length();

        int[][] next = new int[n][26];
        int[][] last = new int[n][26];
        int[] nc = new int[26];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < 26; ++j) {
                next[i][j] = -1;
                last[i][j] = -1;

            }
        }
        Arrays.fill(nc, -1);
        nc[s.charAt(n - 1) - 'a'] = n - 1;

        for (int i = n - 2; i >= 0; --i) {
            for (int c = 0; c < 26; ++c) {
                last[i][c] = last[i + 1][c];
                next[i][c] = nc[c];
            }
            nc[s.charAt(i) - 'a'] = i;
            if (last[i][s.charAt(i + 1) - 'a'] == -1) {
                last[i][s.charAt(i + 1) - 'a'] = i + 1;
            }
        }

        boolean[] filled = new boolean[26];
        Arrays.fill(filled, true);
        for (int i = 0; i < n; ++i) {
            filled[s.charAt(i) - 'a'] = false;
        }

        StringBuilder res = new StringBuilder();
        for (int i = 0; i < n; ) {
            int cur = s.charAt(i) - 'a';
            if (filled[cur]) {
                i += 1;
                continue;
            }

            int nx = findNext(s, n, i, cur, next, last, filled);

            if (nx == i) {
                filled[cur] = true;
                res.append(s.charAt(i));
                i += 1;
            } else {
                i = nx;
            }
        }

        return res.toString();

    }

    private int findNext(String s, int n, int i, int cur, int[][] next, int[][] last, boolean[] filled) {

        if (last[i][cur] == -1) {
            return i;
        }

        int nIdx = last[i][cur];
        boolean hasnextLower = false;
        int idLower = n;
        int valLower = -1;
        for (int c = 0; c < cur; ++c) {
            if (!filled[c] && next[i][c] != -1 && next[i][c] < nIdx) {
                hasnextLower = true;
                if (next[i][c] < idLower) {
                    idLower = next[i][c];
                    valLower = c;
                }

            }
        }


        if (!hasnextLower) {
            return i;
        }

        for (int c = 0; c < 26; ++c) {
            if (c == valLower) {
                continue;
            }
            if (!filled[c] && last[idLower][c] == -1) {
                return i;
            }
        }

        return idLower;
    }
}