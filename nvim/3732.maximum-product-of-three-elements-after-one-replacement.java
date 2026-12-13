package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Integer> q = new PriorityQueue<>((a, b) -> { return Integer.compare(Math.abs(b), Math.abs(a)); });
        for (int a : nums) {
            q.add(a);
        }
        System.out.print(q);
        long res = (long) q.poll() * (long) q.poll();
        System.out.print(res);
        if (res < 0)
            return res *= -100000;
        else
            return res *= 100000;
    }
}
// @leet end
