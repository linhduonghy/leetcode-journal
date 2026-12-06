
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int l = 0, r = (int) (2 * 1e9);

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int x = countUglyNumber(mid, a, b, c);
            if (x == n) {
                if (mid % a == 0 || mid % b == 0 || mid % c == 0) {
                    return mid;
                }
                r = mid - 1;
            } else if (x < n) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return 1;
    }

    private int countUglyNumber(int num, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(a, bc);

        long total = (num / a + num / b + num / c);

        return (int) (total - (num / ab) - (num / ac) - (num / bc) + (num / abc));
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}