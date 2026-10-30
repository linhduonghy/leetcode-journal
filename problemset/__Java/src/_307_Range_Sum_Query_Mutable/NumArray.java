package _307_Range_Sum_Query_Mutable;

// 307. Range Sum Query - Mutable
class NumArray {

    int[] tree;
    int n;
    int[] nums;

    public NumArray(int[] nums) {
        this.n = nums.length;
        this.tree = new int[4 * nums.length];
        this.nums = nums;
        buildTree(1, 0, n - 1);
    }

    private void buildTree(int node, int st, int en) {
        if (st == en) {
            tree[node] = nums[st];
            return;
        }

        int mid = (st + en) / 2;
        buildTree(2 * node, st, mid);
        buildTree(2 * node + 1, mid + 1, en);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public void update(int index, int val) {
        updateRecursive(1, 0, n - 1, index, val);
    }

    private void updateRecursive(int node, int st, int en, int index, int val) {
        if (st == en) {
            tree[node] = val;
            return;
        }

        int mid = (st + en) / 2;
        if (index <= mid) {
            updateRecursive(2 * node, st, mid, index, val);
        } else {
            updateRecursive(2 * node + 1, mid + 1, en, index, val);
        }

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public int sumRange(int left, int right) {
        return sumRecursive(1, 0, n - 1, left, right);
    }

    private int sumRecursive(int node, int st, int en, int left, int right) {
        if (st > right || en < left) {
            return 0;
        }

        if (left <= st && en <= right) {
            return tree[node];
        }

        int mid = (st + en) / 2;
        return sumRecursive(2 * node, st, mid, left, right) + sumRecursive(2 * node + 1, mid + 1, en, left, right);
    }

}