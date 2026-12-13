package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class Solution {
    public String reversePrefix(String s, int k) {
        if (k >= s.length())
            return new StringBuilder(s).reverse().toString();
        StringBuilder ans = new StringBuilder(s.substring(0, k)).reverse();
        ans.append(s.substring(k));
        return ans.toString();
    }
}
// @leet end
