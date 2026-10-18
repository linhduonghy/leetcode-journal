package _43_Multiply_Strings;

import java.util.Arrays;

class Solution {
    public String multiply(String num1, String num2) {

        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int n1 = num1.length();
        int n2 = num2.length();
        int PN = n1 + n2;

        char[] ans = new char[PN];
        Arrays.fill(ans, '0');

        for (int i = n1 - 1; i >= 0; --i) {
            int d1 = num1.charAt(i) - '0';
            for (int j = n2 - 1; j >= 0; --j) {
                int d2 = num2.charAt(j) - '0';
                int pos = i + 1 + j;
                int mul = d1 * d2 + (ans[pos] - '0');

                ans[pos] = (char) ((mul % 10) + '0');

                int nP = (ans[pos - 1] - '0') + mul / 10;
                ans[pos - 1] = (char)(nP + '0');
            }
        }

        int posZ = 0;
        while (posZ < ans.length && ans[posZ] == '0') posZ += 1;

        return String.valueOf(ans, posZ, ans.length - posZ);
    }
}