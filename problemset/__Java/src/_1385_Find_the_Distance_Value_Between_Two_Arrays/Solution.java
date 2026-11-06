package _1385_Find_the_Distance_Value_Between_Two_Arrays;

import java.util.Arrays;

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        Arrays.sort(arr2);

        int cnt = 0;

        int n = arr1.length;
        int m = arr2.length;

        for (int i = 0; i < n; ++i) {
            int greater = findIndexGreaterOrEqual(arr2, m, arr1[i]);
            if (greater < m && arr2[greater] - arr1[i] <= d) {
                continue;
            }

            int lower = findIndexLessOrEqual(arr2, m, arr1[i]);
            if (lower >= 0 && arr1[i] - arr2[lower] <= d) {
                continue;
            }
            cnt += 1;
        }

        return cnt;

    }

    private int findIndexGreaterOrEqual(int[] arr, int n, int x) {
        int low = 0, high = n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= x) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private int findIndexLessOrEqual(int[] arr, int n, int x) {
        int result = -1;
        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] <= x) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }
}