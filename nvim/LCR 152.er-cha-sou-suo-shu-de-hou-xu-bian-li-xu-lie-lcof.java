package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
import java.util.stream.IntStream;
// @leet imports end

// @leet start
class Solution {
    public boolean verifyTreeOrder(int[] postorder) {
        return check(postorder, 0, postorder.length - 1);
    }

    private boolean check(int[] postorder, int l, int r) {
        if (l >= r)
            return true;

        int root = postorder[r];
        int i = l;
        while (i < r && postorder[i++] < root) {
        }
        for (; i < r; i++)
            if (postorder[i] <= root)
                return false;
        return check(postorder, l, i - 1) && check(postorder, i, r - 1);
    }
}
// @leet end
