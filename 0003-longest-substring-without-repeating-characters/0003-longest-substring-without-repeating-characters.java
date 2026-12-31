import java.util.Arrays;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int[] dp = new int[s.length() + 1];
        int[] last = new int[128];

        Arrays.fill(last, -1);

        int start = 0;
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (last[ch] >= start) {
                start = last[ch] + 1;
            }

            last[ch] = i;

            dp[i + 1] = i - start + 1;

            ans = Math.max(ans, dp[i + 1]);
        }

        return ans;
    }
}