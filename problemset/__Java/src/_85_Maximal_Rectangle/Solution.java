package _85_Maximal_Rectangle;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {


    public int maximalRectangle(char[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;
        int[] heights = new int[n];

        int ans = 0;
        for (int i = 0; i < m; i++) {

            int[] prevH = Arrays.copyOf(heights, n);

            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == '0') {
                    heights[j] = 0;
                } else {
                    heights[j] = prevH[j] + 1;
                }

            }

            ans = Math.max(ans, largestRectangleArea(heights));

        }

        return ans;
    }

    class Bar {
        int val;
        int idx;

        public Bar(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public int largestRectangleArea(int[] heights) {

        int n = heights.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Deque<Bar> decSt = new ArrayDeque<>();
        decSt.push(new Bar(-1, -1));
        for (int i = 0; i < n; ++i) {

            while (!decSt.isEmpty()) {
                Bar top = decSt.peek();
                if (top.val >= heights[i]) {
                    decSt.pop();
                } else {
                    left[i] = top.idx;
                    break;
                }
            }

            decSt.push(new Bar(heights[i], i));
        }


        decSt = new ArrayDeque<>();
        decSt.push(new Bar(-1, n));
        for (int i = n - 1; i >= 0; --i) {

            while (!decSt.isEmpty()) {
                Bar top = decSt.peek();
                if (top.val >= heights[i]) {
                    decSt.pop();
                } else {
                    right[i] = top.idx;
                    break;
                }
            }

            decSt.push(new Bar(heights[i], i));
        }

        int res = 0;

        for (int i = n - 1; i >= 0; --i) {
            res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
        }

        return res;
    }
}