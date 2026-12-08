class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashMap<Integer,Boolean> dp = new HashMap<>();
        return check(0,s,wordDict,dp);
    }
    public boolean check(int i , String s, List<String> words,HashMap<Integer,Boolean>dp){
        if(i==s.length()) return true;
        if(dp.containsKey(i)) return dp.get(i);
        for(String word : words){
            if(s.startsWith(word,i)){
                if(check(i+word.length(),s,words,dp)){
                    dp.put(i,true);
                    return true;
                }
            }
        }
        dp.put(i,false);
        return false;
    }
}
