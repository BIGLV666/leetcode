package longestWPI;
class Solution {
    public int longestWPI(int[] hours) {
        int ans = 0;
        int len = hours.length;
        int l = 0;
        int r = 0;
        int low = 0;
        int h = 0;
        for (; r < len; r++) {
            if (hours[r] > 8)
                h++;
            else
                low++;
            while (l <= r && low >= h) {
                if (hours[l] <= 8)
                    l--;
                else
                    h--;
                l++;
            }
            ans = Math.max(ans, h > l ? h + l : 0);
        }
        return ans;
    }
}
