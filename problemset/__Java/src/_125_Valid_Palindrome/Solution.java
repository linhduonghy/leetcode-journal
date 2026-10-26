package _125_Valid_Palindrome;

class Solution {
    public boolean isPalindrome(String s) {

        s = s.toLowerCase();
        int left = 0, right = s.length() - 1;

        while (left <= right) {
            char cleft = s.charAt(left);
            char cright = s.charAt(right);
            if (isAlphanumeric(cleft) && isAlphanumeric(cright)) {
                if (cleft != cright) {
                    return false;
                }
                left += 1;
                right -= 1;
            }

            if (!isAlphanumeric(cleft)) {
                left += 1;
            }

            if (!isAlphanumeric(cright)) {
                right -= 1;
            }
        }
        return true;
    }

        boolean isAlphanumeric(char c) {
        return (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9');
    }
}