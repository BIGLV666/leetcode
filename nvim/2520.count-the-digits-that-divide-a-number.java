package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class Solution {
    public int countDigits(int num) {
        int res = 0;
        int copy = num * 10;
        while (copy > 0) {
            if (num % (copy % 10) == 0)
                res++;
            copy /= 10;
        }
        return res;
    }
}
// @leet end
