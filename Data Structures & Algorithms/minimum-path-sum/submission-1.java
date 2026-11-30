class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        for(int[] i: dp) {
            Arrays.fill(i, -1);
        }
        return minPathSumUtil(grid, 0, 0, dp);
    }

    private int minPathSumUtil(int[][] grid, int row, int col, int[][] dp) {

        if(row > grid.length-1 || col > grid[0].length-1) {
            return Integer.MAX_VALUE/2;
        }
        if (row == grid.length-1 && col == grid[0].length-1) {
            return grid[row][col];
        }
        if(dp[row][col] != -1) {
            return dp[row][col];
        }

        int right = minPathSumUtil(grid, row, col+1, dp) + grid[row][col];
        int bottom = minPathSumUtil(grid, row+1, col, dp) + grid[row][col];

        return dp[row][col] = Math.min(right, bottom);
    }
}