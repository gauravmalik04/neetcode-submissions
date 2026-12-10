class Solution {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        Boolean[][] dp = new Boolean[n+1][m+1];
        return dfs(0,0,s,p,dp);
    }
    public boolean dfs(int i,int j,String s, String p,Boolean[][]dp){
        if(j==p.length()) return i==s.length();
        if(dp[i][j]!=null) return dp[i][j];
        boolean match = i<s.length() && (s.charAt(i)==p.charAt(j) || p.charAt(j)=='.');
        if(j+1<p.length() && p.charAt(j+1)=='*'){
            boolean skip = dfs(i,j+2,s,p,dp);
            boolean take = match && dfs(i+1,j,s,p,dp);
            return dp[i][j] = skip || take;
        }
        if(match) return dp[i][j] = dfs(i+1,j+1,s,p,dp);
        return dp[i][j] = false;
    }
}
