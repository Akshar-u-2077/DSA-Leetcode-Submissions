class Solution {
    public int maxProfit(int[] prices) {
        int profit =0;
        int mincost=prices[0];
        int maxprofit=0;

        for(int i=1;i<prices.length;i++)
        {
            mincost=Math.min(mincost,prices[i]);
            profit=prices[i]-mincost;
            maxprofit=Math.max(profit,maxprofit);
        }
        return maxprofit;
        
    }
}