class Solution {
    public int maxProfit(int[] prices) {
        int profitMax = 0;
        int left = 0;

        for(int right = 1;right<prices.length;right++){
            if(prices[right] < prices[left]) left = right; //new lower price found
            else profitMax = Math.max(profitMax, prices[right] - prices[left]);
        }
        return profitMax;
    }
}
