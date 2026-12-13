package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class Solution {
    public long minInitialStrength(int[] monsters, int[][] boosts) {
        int n = monsters.length;
        long[] diff = new long[n + 1];
        for (int[] b : boosts) {
            diff[b[0]] += b[2];
            diff[b[1] + 1] -= b[2];
        }

        long ans = 0; // 当前所需的最小初始强度
        long prefix = 0; // P[i-1]
        long bonus = 0; // bonus[i]
        for (int i = 0; i < n; i++) {
            bonus += diff[i];
            if (monsters[i] > bonus) // 需要正强度才补
                ans = Math.max(ans, prefix + monsters[i] - bonus);
            prefix += monsters[i];
        }
        return ans;
    }
}
// @leet end
