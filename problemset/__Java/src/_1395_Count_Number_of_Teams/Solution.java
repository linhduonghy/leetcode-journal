package _1395_Count_Number_of_Teams;

// 1395. Count Number of Teams
class Solution {

    public int numTeams(int[] rating) {

        int n = rating.length;

        if (n < 3) {
            return 0;
        }

        int maxVal = rating[0];
        for (int i = 1; i < n; ++i) {
            maxVal = Math.max(maxVal, rating[i]);
        }

        SegmentTree leftTree = new SegmentTree(maxVal + 1);
        SegmentTree rightTree = new SegmentTree(maxVal + 1);

        for (int r : rating) {
            rightTree.add(r, 1);
        }

        int res = 0;

        for (int cur : rating) {

            // remove current val from right tree
            rightTree.add(cur, -1);

            int leftSmaller = leftTree.get(0, cur - 1);
            int leftGreater = leftTree.get(cur + 1, maxVal);

            int rightSmaller = rightTree.get(0, cur - 1);
            int rightGreater = rightTree.get(cur + 1, maxVal);

            res += (leftSmaller * rightGreater) + (leftGreater * rightSmaller);

            // add current val to left tree
            leftTree.add(cur, 1);
        }

        return res;

    }


    static class SegmentTree {

        int n;
        int[] tree;

        public SegmentTree(int n) {
            this.n = n;
            this.tree = new int[4 * n];
        }

        void add(int idx, int val) {
            update(1, 0, n - 1, idx, val);
        }

        int get(int L, int R) {
            return query(1, 0, n - 1, L, R);
        }

        private void update(int node, int st, int en, int idx, int val) {
            if (st == en) {
                tree[node] += val;
                return;
            }

            int mid = (st + en) / 2;

            if (idx <= mid) {
                update(2 * node, st, mid, idx, val);
            } else {
                update(2 * node + 1, mid + 1, en, idx, val);
            }

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        private int query(int node, int st, int en, int left, int right) {
            if (st > right || left > en) {
                return 0;
            }

            if (left <= st && en <= right) {
                return tree[node];
            }

            int mid = (st + en) / 2;

            return query(2 * node, st, mid, left, right) + query(2 * node + 1, mid + 1, en, left, right);
        }

    }
}