package filterRestaurants;

import java.util.*;


class Solution {
    public List<Integer> filterRestaurants(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        return Arrays.stream(restaurants)
        .filter(a -> veganFriendly == 1 ? a[2] == 1&& a[4] <= maxDistance && a[3] <= maxPrice : a[2] != -1&& a[4] <= maxDistance && a[3] <= maxPrice)
        .sorted((a, b) -> {
            if (a[1] == b[1])return b[0] - a[0];
                return b[1] - a[1];
            })
        .map(a -> a[0])
        .toList();
    }
}