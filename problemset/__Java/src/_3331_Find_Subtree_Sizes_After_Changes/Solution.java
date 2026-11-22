package _3331_Find_Subtree_Sizes_After_Changes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

class Solution {

    public static void main(String[] args) {
        new Solution().findSubtreeSizes(new int[]{-1,0,0,1,1,1}, "abaabc");
    }

    public int[] findSubtreeSizes(int[] parent, String s) {

        int n = parent.length;
        int[] pam = parent;

        List<List<Integer>> tree = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            tree.add(new ArrayList<>());
        }

        for (int i = 1 ; i < n; ++i) {
            tree.get(parent[i]).add(i);
        }

        List<List<Integer>> seq = new ArrayList<>();
        for (int i = 0; i < 26; ++i) {
            seq.add(new ArrayList<>());
        }

        dfs(0, -1, tree, seq, s, pam);

        tree = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            tree.add(new ArrayList<>());
        }
        for (int i = 1 ; i < n; ++i) {
            tree.get(pam[i]).add(i);
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        child(0, -1, tree, ans);

        return ans;
    }

    private int child(int u, int p, List<List<Integer>> tree, int[] ans) {

        for (int v : tree.get(u)) {
            if (v != p) {
                ans[u] += child(v, u, tree, ans);
            }
        }

        return ans[u];
    }

    private void dfs(int u, int p, List<List<Integer>> tree, List<List<Integer>> seq, String s, int[] pam) {

        List<Integer> cs = seq.get(s.charAt(u) - 'a');

        if (!cs.isEmpty()) {
            pam[u] = cs.getLast();
        }

        cs.add(u);

        for (int v : tree.get(u)) {

            if (v != p) {
                dfs(v, u, tree, seq, s, pam);
            }

        }

        cs.removeLast();
    }
}