package _1524_Number_of_Sub_arrays_With_Odd_Sum;


class Solution {
    int MOD = (int)1e9 + 7;
    public int numOfSubarrays(int[] arr) {

        long ans = arr[0] % 2 == 1 ? 1 : 0;
        int sum = arr[0];
        int cntOdd = sum % 2 == 1 ? 1 : 0;
        int cntEven = 1 + (cntOdd == 0 ? 1 : 0);

        int n = arr.length;
        for (int i = 1; i < n; ++i) {

            sum += arr[i];
            if(sum % 2 == 0) {
                ans = (ans + cntOdd) % MOD;
                cntEven++;
            } else {
                ans = (ans + cntEven) % MOD;
                cntOdd++;
            }
        }

        return (int) ans;
    }
}