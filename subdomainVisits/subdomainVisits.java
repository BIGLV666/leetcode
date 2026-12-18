package subdomainVisits;
import java.util.*;
class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> countTable = new HashMap<>();
        for (String s : cpdomains) {
            String[] strs = s.split(" ");
            add(strs[1], Integer.valueOf(0), countTable);
        }
        List<String> ans = new ArrayList<>();
        for (var entry : countTable.entrySet()) {
            ans.add(entry.getValue() + " " + entry.getKey());
        }
        return ans;
    }

    private void add(String s, int count, Map<String, Integer> countTable) {
        countTable.put(s, countTable.getOrDefault(s, 0) + count);
        while (true) {
            int index = s.indexOf(".");
            if (index == -1) {
                return;
            }
            s = s.substring(index + 1);
            countTable.put(s, countTable.getOrDefault(s, 0) + count);
        }
    }
}
