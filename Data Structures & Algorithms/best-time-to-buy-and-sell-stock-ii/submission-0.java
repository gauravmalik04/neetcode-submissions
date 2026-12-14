class Solution {
    public int maxProfit(int[] prices) {
        int[][]dp = new int[prices.length][2];
        for(int[]A:dp) Arrays.fill(A,-1);
        return solve(0,true,prices,dp);
    }
    public int solve(int i,boolean canBuy,int[] prices,int[][]dp){
        if(i==prices.length) return 0;
        if(dp[i][canBuy?1:0]!=-1) return dp[i][canBuy?1:0];
        int profit = 0;
        if(canBuy){
            int skip = solve(i+1,true,prices,dp);
            int buy = -prices[i] + solve(i+1,false,prices,dp);
            profit = Math.max(skip,buy);
        }else{
            int skip = solve(i+1,false,prices,dp);
            int sell = prices[i] + solve(i+1,true,prices,dp);
            profit = Math.max(skip,sell);
        }
        return dp[i][canBuy?1:0] = profit;
    }
}