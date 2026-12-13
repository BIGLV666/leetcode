package nvim;
// @leet imports start
import java.util.*;
import java.util.stream.IntStream;
// @leet imports end

// @leet start
class Solution {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        if (time == 0)
            return IntStream.range(0, security.length).boxed().toList();
        if (time * 2 >= security.length)
            return List.of();

        Deque<Integer> left = new ArrayDeque<Integer>();
        Deque<Integer> right = new ArrayDeque<>();

        int li = 0;
        while (li < security.length && left.size() < time) {
            if (left.isEmpty()) {
                left.add(security[li++]);
                continue;
            }

            if (security[li] > left.peekLast())
                left.clear();
            left.add(security[li++]);
        }
        int begin = li;
        if (begin + time >= security.length)
            return List.of();
        int ri = begin + 1;
        while (ri <= begin + time) {
            if (right.isEmpty()) {
                right.add(security[ri++]);
                continue;
            }

            if (security[ri] < right.peekLast())
                right.clear();
            right.add(security[ri++]);
        }

        List<Integer> ans = new ArrayList<>();
        //     ans.add(begin);
        while (begin + time < security.length) { // <= -> <
            if (right.size() == time && left.size() == time && security[begin] <= security[begin - 1]
                    && security[begin] <= security[begin + 1])
                ans.add(begin);
            if (security[begin] > left.peekLast())
                left.clear();
            else if (left.size() == time)
                left.pollFirst();
            ri = begin + time + 1;
            if (ri >= security.length)
                break;
            if (security[ri] < right.peekLast())
                right.clear();
            else if (right.size() == time)
                right.pollFirst();
            left.addLast(security[begin]);
            right.addLast(security[ri]);
            begin++;
        }
        return ans;
    }
}
// @leet end
