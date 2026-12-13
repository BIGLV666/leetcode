package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
// @leet imports end

// @leet start
class ProductOfNumbers {
    private List<Integer> pre;
    private List<Integer> zeo;
    public ProductOfNumbers() {
        pre = new ArrayList<>();
        zeo = new ArrayList<>();
    }

    public void add(int num) {
        if (num == 0) {
            pre.add(0);
            zeo.add(pre.size() - 1);
        } else {
            if (pre.isEmpty())
                pre.add(num);
            else {
                if (pre.get(pre.size() - 1).equals(0))
                    pre.add(num);
                else {
                    pre.add(pre.get(pre.size() - 1) * num);
                }
            }
        }
    }

    public int getProduct(int k) {
        int n = pre.size();
        int before = n - k - 1; // 窗口前一个位置，可能为 -1
        int lastZero = zeo.isEmpty() ? -1 : zeo.get(zeo.size() - 1);
        int last = pre.get(n - 1);

        if (lastZero > before)
            return 0; // 窗口 [before+1, n-1] 里有 0
        if (before < 0 || lastZero == before)
            return last; // 整数组 / 窗口前正好是 0
        return last / pre.get(before);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
// @leet end
