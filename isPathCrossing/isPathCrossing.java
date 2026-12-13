package isPathCrossing;

import java.util.*;

// 其中 path[i] 的值可以是 'N'、'S'、'E' 或者 'W'，分别表示向北、向南、向东、向西移动一个单位。
class Solution {
    public boolean isPathCrossing(String path) {
        Set<List<Integer>> ans = new HashSet<>();
        List<Integer> root = new ArrayList<>();
        root.add(0, 0);
        ans.add(root);
        for (char ch : path.toCharArray()) {
            var next = get(ch, root);
            if (ans.contains(next))
                return false;
            ans.add(next);
            root = next;
        }
        return true;
    }
    private List<Integer> get(char ch, List<Integer> root) {
        return switch (ch) {
            case 'N' -> List.of(root.get(0), root.get(1) + 1);
            case 'S' -> List.of(root.get(0), root.get(1) - 1);
            case 'E' -> List.of(root.get(0) + 1, root.get(1));
            case 'W' -> List.of(root.get(0) - 1, root.get(1));
            default -> null;
        };
    }
}
