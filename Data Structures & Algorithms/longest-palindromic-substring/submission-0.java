class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        if(n==1) return s;
        Boolean[][] dp = new Boolean[n][n];
        int start = 0;
        int maxLen = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            for(int j=n-1;j>=0;j--){
                if(isPalindrome(i,j,s,dp)){
                    int len = j-i+1;
                    if(len>maxLen){
                        maxLen = len;
                        start=i;
                    }
                }
            }
        }
        return s.substring(start,start+maxLen); 
    }
    public boolean isPalindrome(int i, int j, String s, Boolean[][] dp){
        if(i>=j) return true;
        if(dp[i][j]!=null) return dp[i][j];
        if(s.charAt(i)!=s.charAt(j)) return dp[i][j] = false;
        return dp[i][j] = isPalindrome(i+1,j-1,s,dp);
    }
}
