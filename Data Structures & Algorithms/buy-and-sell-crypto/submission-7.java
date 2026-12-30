class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int max = 0;

        for(int right = 1; right < prices.length; right++) {
            if(prices[left] < prices[right]){
                //Condition is valid
                int profit = prices[right] - prices[left];
                max = Math.max(profit, max);
            }
            else {
                left = right;
            }
        }

        return max;
    }
}
