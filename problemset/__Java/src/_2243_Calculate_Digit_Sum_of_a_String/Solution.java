package _2243_Calculate_Digit_Sum_of_a_String;

class Solution {
    public String digitSum(String s, int k) {

        StringBuilder t;
        while (s.length() > k) {
            int n = s.length();
            t = new StringBuilder();
            int c = 0;
            for (int i = 0; i < n; i++) {
                c += s.charAt(i) - '0';
                if ((i + 1) % k == 0) {
                    t.append(c);
                    c = 0;
                }
            }

            if (n % k != 0) {
                t.append(c);
            }

            s = t.toString();
        }

        return s;
    }
}