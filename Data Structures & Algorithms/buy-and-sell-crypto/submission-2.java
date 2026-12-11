class Solution {
    public int maxProfit(int[] prices) {
        int minBuyPrice = prices[0], maxProfit=0;;
        for(int i=1;i<prices.length;i++) {
            if(prices[i] < minBuyPrice) {
                minBuyPrice = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, (prices[i] - minBuyPrice));
            }
        }
        return maxProfit; 
    }
}
