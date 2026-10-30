package _3841_Palindromic_Path_Queries_in_a_Tree;

import java.util.ArrayList;
import java.util.List;

// 3841. Palindromic Path Queries in a Tree
class Solution {

    int[] flattenTree;
    int[] tin;
    int[] tout;
    int[] value;
    List<List<Integer>> adj;
    int n;
    int counter;
    int logN;
    int[] depth;
    int[][] up;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {

        this.n = n;
        this.adj = new ArrayList<>(n);
        this.value = new int[n];

        this.flattenTree = new int[2 * n];
        this.tin = new int[n];
        this.tout = new int[n];
        this.counter = -1;

        this.logN = 32 - Integer.numberOfLeadingZeros(n) + 1;
        this.depth = new int[n];
        this.up = new int[n][logN];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; ++i) {
            int[] e = edges[i];
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        for (int i = 0; i < n; ++i) {
            // transform value into unique bit position
            // so rearrange to palindrome if only one bit set after xor all values
            this.value[i] = 1 << (s.charAt(i) - 'a');
        }

        dfs(0, 0, 0);

        // fill binary lifting table
        for (int j = 1; j < logN; j++) {
            for (int i = 0; i < n; i++) {
                up[i][j] = up[up[i][j - 1]][j - 1];
            }
        }

        SegmentTree st = new SegmentTree(2 * n);
        st.build(1, 0, 2 * n - 1);


        int qs = queries.length;
        List<Boolean> res = new ArrayList<>(qs);

        for (int i = 0; i < qs; ++i) {
            String[] t = queries[i].split(" ");
            if (t[0].equals("query")) {
                int u = Integer.valueOf(t[1]);
                int v = Integer.valueOf(t[2]);
                res.add(canPalindrome(u, v, st));
            } else {
                int u = Integer.valueOf(t[1]);
                int val = 1 << (t[2].charAt(0) - 'a');
                this.value[u] = val;
                st.update(1, 0, 2 * n - 1, tin[u], val);
                st.update(1, 0, 2 * n - 1, tout[u], val);
            }
        }

        System.out.println(res);
        return res;
    }

    private boolean canPalindrome(int u, int v, SegmentTree st) {
        int lca = getLCA(u, v);

        int rootToU = st.query(1, 0, 2 * n - 1, 0, tin[u]);
        int rootToV = st.query(1, 0, 2 * n - 1, 0, tin[v]);

        int mask = rootToU ^ rootToV ^ value[lca];

        return (mask & (mask - 1)) == 0;
    }


    void dfs(int u, int p, int d) {
        tin[u] = ++counter;
        flattenTree[counter] = value[u];

        depth[u] = d;
        up[u][0] = p;

        for (Integer v : adj.get(u)) {
            if (v != p) {
                dfs(v, u, d + 1);
            }
        }

        tout[u] = ++counter;
        flattenTree[counter] = value[u];
    }

    public int getLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int temp = u;
            u = v;
            v = temp;
        }

        int diff = depth[u] - depth[v];
        for (int j = 0; j < logN; j++) {
            if (((diff >> j) & 1) == 1) {
                u = up[u][j];
            }
        }

        if (u == v) {
            return u;
        }

        for (int j = logN - 1; j >= 0; j--) {
            if (up[u][j] != up[v][j]) {
                u = up[u][j];
                v = up[v][j];
            }
        }

        return up[u][0];
    }

    class SegmentTree {
        int[] tree;

        public SegmentTree(int n) {
            tree = new int[4 * n + 1];
        }

        public void build(int node, int st, int en) {
            if (st == en) {
                tree[node] = flattenTree[st];
                return;
            }

            int mid = (st + en) / 2;
            build(2 * node, st, mid);
            build(2 * node + 1, mid + 1, en);

            tree[node] = tree[2 * node] ^ tree[2 * node + 1];
        }

        public int query(int node, int st, int en, int left, int right) {
            if (right < st || left > en) {
                return 0;
            }

            if (left <= st && en <= right) {
                return tree[node];
            }

            int mid = (st + en) / 2;
            return query(2 * node, st, mid, left, right) ^ query(2 * node + 1, mid + 1, en, left, right);
        }

        public void update(int node, int st, int en, int index, int value) {
            if (st == en) {
                tree[node] = value;
                return;
            }

            int mid = (st + en) / 2;
            if (index <= mid) {
                update(2 * node, st, mid, index, value);
            } else {
                update(2 * node + 1, mid + 1, en, index, value);
            }

            tree[node] = tree[2 * node] ^ tree[2 * node + 1];
        }
    }
}