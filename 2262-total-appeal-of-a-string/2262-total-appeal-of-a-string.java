
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long[] dp = new long[n];

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            long prev = (i == 0) ? 0 : dp[i - 1];

            dp[i] = prev + (i - last[ch]);

            last[ch] = i;

            ans += dp[i];
        }

        return ans;
    }
}
