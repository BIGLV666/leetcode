package nvim;
// @leet imports start
import java.math.*;
import java.util.*;
import java.util.stream.IntStream;
// @leet imports end

// @leet start
class Solution {
    public int maximumPopulation(int[][] logs) {
        TreeMap<Integer, Integer> table = new TreeMap<>();
        for (int[] arr : logs) {
            IntStream.range(arr[0], arr[1]).forEach(a -> table.put(a, table.getOrDefault(a, 0) + 1));
        }
        int maxCount = 0;
        int year = 0;
        for (var entry : table.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                year = entry.getKey();
            }
        }
        return year;
    }
}
// @leet end
