package _2124_Check_if_All_A's_Appears_Before_All_B's;

class Solution {
    public boolean checkString(String s) {
        boolean hasB = false;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == 'a') {
                if (hasB) {
                    return false;
                }
            } else {
                hasB = true;
            }
        }
        return true;
    }
}