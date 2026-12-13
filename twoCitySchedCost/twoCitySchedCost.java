package twoCitySchedCost;

import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int twoCitySchedCost(int[][] costs) {
        int sum = 0;
        for (int[] cost : costs) {
            sum += cost[0];
        }

        Arrays.sort(costs, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] - o1[1] - (o2[0] - o2[1]);
            }
        });
        int n = costs.length / 2;
        for (; n < costs.length; n++) {
            sum = sum - costs[n][0] + costs[n][1];
        }
        return sum;
    }
}
