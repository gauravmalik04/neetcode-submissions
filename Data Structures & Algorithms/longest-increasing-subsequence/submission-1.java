class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length];
        for(int[] a:dp) Arrays.fill(a,-1);
        return lis(0,-1,nums,dp);
    }
    public int lis(int i,int j,int[] arr,int[][] dp){
        if(i==arr.length) return 0;
        if(dp[i][j+1]!=-1) return dp[i][j+1];
        int skip = lis(i+1,j,arr,dp);
        if(j==-1 || arr[i] > arr[j]){
            int take = 1 + lis(i+1,i,arr,dp);
            return dp[i][j+1] =  Math.max(skip,take);
        }
        return dp[i][j+1] = skip;
    }
}
