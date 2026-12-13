package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end
import leetcode.TreeNode;
// @leet start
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
    private int res;
    public int countDominantNodes(TreeNode root) {
        res = 0;
        dfs(root);
        return res;
    }

    private int dfs(TreeNode node) {
        if (node == null)
            return Integer.MIN_VALUE;

        int maxLeft = dfs(node.left);
        int maxRight = dfs(node.right);
        int childMax = Math.max(maxLeft, maxRight);
        if (childMax <= node.val) {
            res++;
        }
        return Math.max(node.val, childMax);
    }
}
// @leet end
