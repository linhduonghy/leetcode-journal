package _2911_Minimum_Changes_to_Make_K_Semi_palindromes;

import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        new Solution().minimumChanges("abcdef", 2);
    }

    public int minimumChanges(String s, int k) {

        int n = s.length();

        int[][] changes = new int[n][n];
        StringBuilder sb;
        for (int i = 0; i < n; i++) {
            sb = new StringBuilder();
            for (int j = i; j < n; j++) {
                sb.append(s.charAt(j));
                changes[i][j] = getMinChangesToSemiPalindrome(sb, n);
            }
        }

        int[][] dp = new int[n][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], n);
        }

        for (int i = 0; i < n; i++) {
            dp[i][1] = changes[0][i];
        }

        for (int i = 1; i < n; i++) {
            for (int z = 2; z <= k; z++) {
                for (int i0 = 0; i0 < i; ++i0) {
                    dp[i][z] = Math.min(dp[i][z], dp[i0][z - 1] + changes[i0 + 1][i]);
                }
            }
        }

        return dp[n - 1][k];
    }

    private int getMinChangesToSemiPalindrome(StringBuilder s, int maxLen) {
        int n = s.length();
        if (n == 1) {
            return maxLen;
        }

        int mi = getMinChangesToSemiPalindrome(s, n, 1);;

        for (int d = 2; d * d <= n; ++d) {
            if (n % d == 0) {
                int m1 = getMinChangesToSemiPalindrome(s, n, d);
                mi = Math.min(m1, mi);
                if (d * d < n) {
                    int m2 = getMinChangesToSemiPalindrome(s, n, n / d);
                    mi = Math.min(mi, Math.min(m1, m2));
                }
            }
        }

        return mi;
    }

    private int getMinChangesToSemiPalindrome(StringBuilder s, int n, int d) {
        int ans = 0;
        for (int i = 0; i < d; ++i) {

            int l = i, r = i + ((n - 1 - i) / d) * d;
            while (l < r) {
                if (s.charAt(l) != s.charAt(r)) {
                    ans++;
                }
                l += d;
                r -= d;
            }
        }

        return ans;
    }
}