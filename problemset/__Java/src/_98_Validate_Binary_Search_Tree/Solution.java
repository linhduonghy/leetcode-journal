package _98_Validate_Binary_Search_Tree;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}


// 98. Validate Binary Search Tree
class Solution {
    public boolean isValidBST(TreeNode root) {
        int rootVal = root.val;
        if (root.left != null) {
            if (root.left.val >= rootVal) {
                return false;
            }
        }
        if (root.right != null) {
            if (root.right.val <= rootVal) {
                return false;
            }
        }

        return dfs(root.left, rootVal, -Long.MAX_VALUE) & dfs(root.right, Long.MAX_VALUE, rootVal);
    }

    private boolean dfs(TreeNode root, long leftVal, long rightVal) {
        if (root == null) {
            return true;
        }

        if (root.left == null && root.right == null) {
            return true;
        }

        boolean isBST = true;

        if (root.left != null) {
            if (root.left.val >= root.val || (root.left.val >= leftVal) || (root.left.val <= rightVal)) {
                return false;
            }

            isBST = dfs(root.left, root.val, rightVal);
        }

        if (root.right != null) {
            if (root.right.val <= root.val || (root.right.val >= leftVal) || (root.right.val <= rightVal)) {
                return false;
            }

            isBST &= dfs(root.right, leftVal, root.val);
        }

        return isBST;
    }
}