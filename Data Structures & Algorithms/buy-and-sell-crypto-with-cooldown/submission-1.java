class Solution {
    HashMap<String, Integer> dp = new HashMap<>();
    public int maxProfit(int[] prices) {
        return maxProfitUtil(prices, 0, true);
    }

    private int maxProfitUtil(int[] prices, int i, boolean buying) {
        if(i >= prices.length) return 0;

        // Make state
        String key = i+"-"+buying;

        // Return if state is already computed
        if(dp.containsKey(key)) return dp.get(key);


        if(buying) {
            // Ready to buy or cooldown, not sold anything previous index
           int buy = maxProfitUtil(prices, i+1, false) - prices[i];
           int cooldown = maxProfitUtil(prices, i+1, true);
            dp.put(key, Math.max(buy, cooldown));
        } else {
            // already bought, take decision to sell or cooldown
            int sell = maxProfitUtil(prices, i+2, true) +prices[i];
           int cooldown = maxProfitUtil(prices, i+1, false);
           dp.put(key, Math.max(sell, cooldown));
        }
        return dp.get(key);
    }
}
