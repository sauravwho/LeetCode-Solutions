class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int totalPyramids = 0;
        int[][] dp = new int[m][n];
        for(int i = 0; i<m; i++){
            System.arraycopy(grid[i], 0, dp[i], 0, n);
        }
        for(int i = m-2; i>=0; i--){
            for(int j = 1; j<n-1; j++){
                if(dp[i][j]==1){
                    dp[i][j] = 1+Math.min(dp[i+1][j], Math.min(dp[i+1][j-1], dp[i+1][j+1]));
                    totalPyramids += dp[i][j]-1;
                }
            }
        }
        for(int i = 0; i<m; i++){
            System.arraycopy(grid[i], 0, dp[i], 0,n);
        }
        for(int i = 1; i<m; i++){
            for(int j=1; j<n-1; j++){
                if(dp[i][j]==1){
                    dp[i][j] = 1+Math.min(dp[i-1][j], Math.min(dp[i-1][j-1], dp[i-1][j+1]));
                    totalPyramids += dp[i][j]-1;
                }
            }
        }
        return totalPyramids;
    }
}