package _76_Minimum_Window_Substring;

class Solution {

    public String minWindow(String s, String t) {

        int[] destCount = new int[58];
        for (int i = 0; i < t.length(); ++i) {
            destCount[t.charAt(i) - 'A'] += 1;
        }

        int[] windowCount = new int[58];
        windowCount[s.charAt(0) - 'A'] += 1;

        int n = s.length();
        int left = 0, right = 0;
        int minLength = n + 1, startIndex = -1;
        while (right < n) {

            while (right < n && !isInclude(windowCount, destCount, left, right)) {
                right += 1;
                if (right < n) {
                    windowCount[s.charAt(right) - 'A'] += 1;
                }
            }

            if (right < n) {
                while (left <= right && isInclude(windowCount, destCount, left, right)) {
                    if (right - left + 1 < minLength) {
                        minLength = right - left + 1;
                        startIndex = left;
                    }
                    int c = s.charAt(left) - 'A';
                    if (windowCount[c] > 0) {
                        windowCount[c] -= 1;
                    }
                    left += 1;
                }
            }

        }

        if (startIndex == -1) {
            return "";
        }


        return s.substring(startIndex, startIndex + minLength);

    }

    private boolean isInclude(int[] windowCount, int[] destCount, int left, int right) {
        for (int i = 0; i < 58; ++i) {
            if (destCount[i] > 0 && windowCount[i] < destCount[i]) {
                return false;
            }
        }
        return true;
    }

}