package __content.w529;

public class A {
    class Solution {
        public int countDominantElements(int[] nums) {

            int cnt = 0;
            int n = nums.length;
            if (n == 1) {
                return 1;
            }
            for (int i = 1; i < n - 1; ++i) {
                if (nums[i] * 2 >= (nums[i - 1] + nums[i + 1])) {
                    cnt += 1;
                }
            }
            cnt += (nums[0] >= nums[1] ? 1 : 0) + (nums[n - 1] >= nums[n - 2] ? 1 : 0);
            return cnt;
        }
    }
}
