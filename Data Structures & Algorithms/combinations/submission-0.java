class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> answer = new ArrayList<>();
        generate(1,n,k,new ArrayList<>(),answer);
        return answer;
    }
    public void generate(int start,int n,int k,List<Integer> curr,List<List<Integer>> answer){
        if(k==0){
            answer.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<=n;i++){
            curr.add(i);
            generate(i+1,n,k-1,curr,answer);
            curr.remove(curr.size()-1);
        }
    }
}