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
    public List<Integer> largestValues(TreeNode root) {
        if (root == null) {
            return List.of();
        }
        Deque<TreeNode> dq = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();
        res.add(root.val);
        dq.addLast(root);
        while (!dq.isEmpty()) {
            int max = Integer.MIN_VALUE;
            int len = dq.size();
            for (int i = 0; i < len; i++) {
                var node = dq.pollFirst();
                if (node.left != null) {
                    dq.addLast(node.left);
                }
                if (node.right != null) {
                    dq.addLast(node.right);
                }

                max = Math.max(node.val, max);
            }
            res.add(max);
        }
        return res;
    }
}
// @leet end
