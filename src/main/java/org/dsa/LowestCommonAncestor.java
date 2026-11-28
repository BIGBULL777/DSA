package org.dsa;

public class LowestCommonAncestor {
    public static class TreeNode {
        Integer val;
        TreeNode left;
        TreeNode right;
    }

    public TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {

        // Base cases
        if (root == null || root == p || root == q) {
            return root;
        }

        // Search both subtrees
        TreeNode left = lowestCommonAncestor(root.left, p, q);

        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // Both sides found a target
        if (left != null && right != null) {
            return root;
        }

        // Propagate the non-null result
        return left != null ? left : right;
    }
}
