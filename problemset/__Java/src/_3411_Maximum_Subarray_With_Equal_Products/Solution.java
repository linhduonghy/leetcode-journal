package _3411_Maximum_Subarray_With_Equal_Products;

class Solution {
    public int maxLength(int[] nums) {

        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; ++i) {
            int prod = 1;
            int g = 0;
            int l = 1;
            for (int j = i; j < n; ++j) {
                prod *= nums[j];
                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);
                if (prod == l * g) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }

    int gcd(int a, int b) {

        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        return a;

    }

    int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }
}