package __content._weeklycontest_524;

public class A {
    public int minDeletions(int[] nums) {

        int res = 0;
        int i = 0;
        while (i < nums.length) {
            int j;
            for (j = i + 1; j < nums.length; ++j) {
                if (nums[j] == nums[i]) {
                    res += 1;
                } else {
                    break;
                }
            }
            i = j;
        }
        return res;
    }
}
