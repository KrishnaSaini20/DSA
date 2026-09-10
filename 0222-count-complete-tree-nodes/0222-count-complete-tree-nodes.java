/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
   public int countNodes(TreeNode root) {
    if (root == null) return 0;

    int leftHeight = getHeight(root, true);
    int rightHeight = getHeight(root, false);

    if (leftHeight == rightHeight) {
        // Perfect subtree: 2^h - 1 nodes
        return (1 << leftHeight) - 1;
    }
    // Not perfect: recurse both sides, +1 for root
    return countNodes(root.left) + countNodes(root.right) + 1;
}

private int getHeight(TreeNode node, boolean leftmost) {
    int h = 0;
    while (node != null) {
        h++;
        node = leftmost ? node.left : node.right;
    }
    return h;
}
}