package _84_Largest_Rectangle_in_Histogram;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {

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

        int[] prevSmaller = new int[n];
        Arrays.fill(prevSmaller, -1);

        Deque<Bar> decSt = new ArrayDeque<>();
        decSt.push(new Bar(-1, -1));
        for (int i = 0; i < n; ++i) {

            while (!decSt.isEmpty()) {
                Bar top = decSt.peek();
                if (top.val >= heights[i]) {
                    decSt.pop();
                } else {
                    prevSmaller[i] = top.idx;
                    break;
                }
            }

            decSt.push(new Bar(heights[i], i));
        }

        int res = 0;

        decSt = new ArrayDeque<>();
        decSt.push(new Bar(-1, n));

        for (int i = n - 1; i >= 0; --i) {

            while (!decSt.isEmpty()) {
                Bar top = decSt.peek();
                if (top.val >= heights[i]) {
                    decSt.pop();
                } else {
                    int r = top.idx;
                    res = Math.max(res, heights[i] * (r - prevSmaller[i] - 1));
                    break;
                }
            }

            decSt.push(new Bar(heights[i], i));
        }

        return res;
    }
}