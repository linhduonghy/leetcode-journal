package _95_Unique_Binary_Search_Trees_II;

import java.util.*;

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

class Solution {

    boolean[] visited;

    public static void main(String[] args) {
        new Solution().generateTrees(3);
    }

    public List<TreeNode> generateTrees(int n) {

        List<TreeNode> res = new ArrayList<>();
        visited = new boolean[n + 1];

        for (int i = 1; i <= n; ++i) {

            List<TreeNode> trees = new ArrayList<>();
            dfs(n, i, visited, new TreeNode(-1), trees);

            for (TreeNode tree : trees) {
                boolean isContain = false;
                for (TreeNode resNode : res) {
                    if (equal(resNode, tree)) {
                        isContain = true;
                        break;
                    }
                }
                if (!isContain) {
                    res.add(tree);
                }
            }
        }

        return res;
    }

    private void dfs(int n, int val, boolean[] visited, TreeNode root, List<TreeNode> trees) {

        add(root, val);
        visited[val] = true;

        boolean fullTree = true;
        for (int i = 1; i <= n; ++i) {
            if (!visited[i]) {
                fullTree = false;
            }
        }

        if (fullTree) {
            trees.add(clone(root.right));
        }

        for (int i = 1; i <= n; ++i) {
            if (!visited[i]) {
                dfs(n, i, visited, root, trees);
            }
        }

        visited[val] = false;
        remove(root, val);

    }

    void add(TreeNode root, int val) {
        if (val < root.val) {
            if (root.left == null) {
                root.left = new TreeNode(val);
            } else {
                add(root.left, val);
            }
        } else {
            if (root.right == null) {
                root.right = new TreeNode(val);
            } else {
                add(root.right, val);
            }
        }
    }

    void remove(TreeNode root, int val) {
        if (val < root.val) {
            if (root.left != null) {
                if (root.left.val == val) {
                    root.left = null;
                    return;
                }
                remove(root.left, val);
            }
        } else {
            if (root.right != null) {
                if (root.right.val == val) {
                    root.right = null;
                    return;
                }
                remove(root.right, val);
            }
        }
    }

    TreeNode clone(TreeNode root) {

        if (root == null) {
            return null;
        }

        TreeNode newRoot = new TreeNode(root.val);
        newRoot.left = clone(root.left);
        newRoot.right = clone(root.right);

        return newRoot;

    }

    boolean equal(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) {
            return true;
        }

        if (root1 == null || root2 == null) {
            return false;
        }

        if (root1.val != root2.val) {
            return false;
        }

        return equal(root1.left, root2.left) && equal(root1.right, root2.right);
    }
}