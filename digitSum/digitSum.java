package digitSum;
class Solution {
    public String digitSum(String s, int k) {
        StringBuilder ans = new StringBuilder(s);
        while (true) {
            if (k >= ans.length()) {
                return ans.toString();
            }
            ans = f(ans, k);
        }
    }

    private StringBuilder f(StringBuilder s, int k) {
        StringBuilder ans = new StringBuilder();
        int count = 0;
        long sum = -1;
        for (int i = 0; i < s.length(); i++) {
            if (count == k) {
                ans.append(String.valueOf(sum));
                sum = -1;
                count = 0;
            }
            count++;
            sum = sum == -1 ? s.charAt(i) - '0' : sum + s.charAt(i) - '0';
        }
        if (sum != -1)
            ans.append(String.valueOf(sum));
        return ans;
    }
}
