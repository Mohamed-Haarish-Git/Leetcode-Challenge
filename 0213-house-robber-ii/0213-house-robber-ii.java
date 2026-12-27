class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] dp1 = new int[n];
        Arrays.fill(dp1, -1);
        int[] dp2 = new int[n];
        Arrays.fill(dp2, -1);
        int first = robber(nums, n - 2, dp1, 0);
        int second = robber(nums, n - 1, dp2, 1);
        return Math.max(first, second);
    }
    public int robber(int[] arr, int index, int[] dp, int start){
        if(index < start) return 0;
        if(index == start) return arr[start];
        if(dp[index] != -1) return dp[index];
        int left = arr[index] + robber(arr, index - 2, dp, start);
        
        
        int right =  robber(arr, index - 1, dp, start);
        
        return dp[index] = Math.max(left, right);
        
    }
}