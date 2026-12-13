package nvim;
// @leet imports start
import java.util.*;
import java.util.stream.IntStream;

// @leet imports end

// @leet start
class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<Node> ans = new PriorityQueue<>(k, (a, b) -> a.val - b.val);
        IntStream.range(0, nums.length).forEach(a -> {
            ans.add(new Node(nums[a], a));
            if (ans.size() > k)
                ans.poll();
        });

        return ans.stream().sorted((a, b) -> a.index - b.index).mapToInt(a -> a.val).toArray();
    }
    class Node {
        int val;
        int index;
        Node(int val, int index) {
            this.val = val;
            this.index = index;
        }
    }
}
// @leet end
