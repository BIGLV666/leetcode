package minimumSumSubarray;
import java.util.*;

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int ans = Integer.MAX_VALUE;
        for (; l < r; l++) {
            int left = 0;
            int right = 0;
            int sum = 0;

            while (right < nums.size()) {
                if (right - left < l - 1) {
                    sum += nums.get(right);
                    continue;
                }
                ans = Math.min(ans, sum > 0 ? sum : ans);
                sum += nums.get(right);
                sum -= nums.get(left);
                if (ans == 1)
                    return 1;
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
