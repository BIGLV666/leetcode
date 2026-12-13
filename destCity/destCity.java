package destCity;
import java.util.*;
import java.util.stream.Collectors;

class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> ans = paths.stream().map(a -> a.get(0)).collect(Collectors.toSet());
        return paths.stream().filter(a -> !ans.contains(a.get(1))).findAny().get().get(1);
    }
}
