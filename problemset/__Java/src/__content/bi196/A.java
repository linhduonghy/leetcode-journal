package __content.bi196;

public class A {
    public String[] assignUmbrella(int[] rain) {

        int n = rain.length;

        int alice = 0, bob = 0;
        String[] ans = new String[n];

        for (int i = 0; i < n - 1; ++i) {
            if (rain[i] == 0) {
                ans[i] = "None";
                continue;
            }

            if (rain[i + 1] == 0) {
                ans[i] = "Bob";
                bob++;
                continue;
            }

            if (bob < alice) {
                ans[i] = "Bob";
                bob++;
            } else {
                ans[i] = "Alice";
                alice++;
            }
        }

        if (rain[n - 1] == 1) {
            ans[n - 1] = "Bob";
        } else {
            ans[n - 1] = "None";
        }

        return ans;
    }
}
