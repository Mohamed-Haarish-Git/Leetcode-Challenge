class Solution {
    public int uniquePathsWithObstacles(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        for(int i = 0; i < m; i++){
            Arrays.fill(dp[i], -1);
        }
         return f(matrix, m-1, n-1, dp);
    }
    public int f(int[][] matrix, int i, int j, int[][] dp){
        if(i >= 0 && j >= 0 && matrix[i][j] == 1) return 0;
        if(i == 0 && j == 0){
            return 1;
        }
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int up = f(matrix, i-1, j, dp);
        int left = f(matrix, i, j-1, dp);
        return dp[i][j] = up + left;
    }
}