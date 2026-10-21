package _3863_Minimum_Operations_to_Sort_a_String;

class Solution {
    public int minOperations(String s) {

        if (s.length() == 1) {
            return 0;
        }

        if (s.length() == 2 && s.charAt(0) > s.charAt(1)) {
            return -1;
        }

        char mn = s.charAt(0), mx = s.charAt(0);
        int imin = 0, imax = 0;
        boolean isSorted = true;
        int n = s.length();
        for (int i = 1; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (s.charAt(i - 1) > c) {
                isSorted = false;
            }

            if (c < mn) {
                mn = c;
                imin = i;
            }

            if (c >= mx) {
                mx = c;
                imax = i;
            }
        }

        if (isSorted) {
            return 0;
        }

        if (imin == 0 || imax == n - 1) {
            return 1;
        }

        if ((imax != 0 && s.charAt(0) <= s.charAt(imax)) || (imin != n - 1 && s.charAt(n - 1) >= s.charAt(imin))) {
            return 2;
        }

        return 3;

    }
}
