package equalSubstring;

import java.util.PriorityQueue;

class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != t.charAt(i)) {
                pq.add(Math.abs(s.charAt(i) - t.charAt(i)));
            }
        }
        int count = 0;
        while (!pq.isEmpty()) {
            maxCost -= pq.poll();
            if (maxCost < 0)
                return count--;
            else if (maxCost == 0)
                return count;
        }
        return count;
    }
}
