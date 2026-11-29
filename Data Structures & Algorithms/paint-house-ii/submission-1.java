class Solution {
        public int minCostII(int[][] costs) {
        int[][] dp = new int[costs.length][costs[0].length+1];
        for(int[] i: dp) {
            Arrays.fill(i, -1);
        }
        return minCostUtil(costs, 0, costs[0].length, dp);
    }

    private int minCostUtil(int[][] costs, int row, int prev, int[][] dp) {
        int min = Integer.MAX_VALUE;
        if (row >= costs.length) return 0;

        if(dp[row][prev] != -1) {
            return dp[row][prev];        
        }
        for (int i=0;i<costs[0].length;i++) {
            if (prev != i) {
                min = Math.min(costs[row][i] + minCostUtil(costs, row+1, i, dp), min);
            }
        }
        return dp[row][prev] = min;
    } 
}
