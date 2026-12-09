class Solution {
    public int findNumberOfLIS(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n][2]; // 0 index : length of LIS starting at i, 1 index : count of such subsequences
        for(int[] a: dp) Arrays.fill(a,-1);
        int maxLen = 0;
        int count = 0;
        for(int i=0;i<n;i++){
            dfs(i,arr,dp);
            int[] current = dp[i];
            if(current[0] > maxLen){
                maxLen = current[0];
                count = current[1];
            }else if(current[0] == maxLen){
                count = current[1] + count;
            }
        }
        return count;
    }
    public void dfs(int i,int[] arr, int[][] dp){
        if(dp[i][0] != -1) return;
        int maxLen = 1, maxCount = 1;
        for(int j=i+1;j<arr.length;j++){
            if(arr[j] > arr[i]){
                dfs(j,arr,dp);
                int[] next = dp[j];
                if(1 + next[0] > maxLen){
                    maxLen = 1 + next[0];
                    maxCount = next[1];
                }
                else if(1 + next[0] == maxLen){
                    maxCount += next[1];
                }
            }
        }
        dp[i] = new int[]{maxLen,maxCount};
    }
}
