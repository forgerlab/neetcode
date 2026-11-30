class Solution {
    public int minPathSum(int[][] grid) {
        // int[][] dp = new int[grid.length][grid[0].length];
        // for(int[] i: dp) {
        //     Arrays.fill(i, -1);
        // }
        return minPathSumUtil(grid);
    }

    private int minPathSumUtil(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for(int row=0;row<m;row++) {
            for(int col=0;col<n;col++) {
                if(row == 0 && col == 0) continue;
                else if (row <= 0) {
                    grid[row][col] += grid[row][col-1];
                }
                else if (col <= 0) {
                    grid[row][col] += grid[row-1][col];
                } else {
                     grid[row][col] = grid[row][col] + Math.min(
                    grid[row-1][col],
                    grid[row][col-1]);
                }
            }
        }
        return grid[m-1][n-1];
    }

//  Recursion + memoization 
    // private int minPathSumUtil(int[][] grid, int row, int col, int[][] dp) {

    //     if(row > grid.length-1 || col > grid[0].length-1) {
    //         return Integer.MAX_VALUE/2;
    //     }
    //     if (row == grid.length-1 && col == grid[0].length-1) {
    //         return grid[row][col];
    //     }
    //     if(dp[row][col] != -1) {
    //         return dp[row][col];
    //     }

    //     int right = minPathSumUtil(grid, row, col+1, dp) + grid[row][col];
    //     int bottom = minPathSumUtil(grid, row+1, col, dp) + grid[row][col];

    //     return dp[row][col] = Math.min(right, bottom);
    // }
}