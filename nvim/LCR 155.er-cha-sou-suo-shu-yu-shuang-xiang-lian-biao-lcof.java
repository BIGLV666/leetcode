package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start

class Solution {
    private Node head;
    private Node pre;
    public Node treeToDoublyList(Node root) {
        if (root == null)
            return null;
        Node dummy = new Node(0);
        pre = dummy;
        dfs(root);

        Node head = dummy.right; // 最小节点
        head.left = pre; // 首尾互连，构成环
        pre.right = head;
        return head;
    }

    private void dfs(Node root) {
        if (root == null)
            return;
        dfs(root.left);
        pre.right = root;
        root.left = pre;
        pre = root;
        dfs(root.right);
    }
}
// @leet end
class Node {
    public int val;
    public Node left;
    public Node right;

    public Node() {
    }

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right) {
        val = _val;
        left = _left;
        right = _right;
    }
}
