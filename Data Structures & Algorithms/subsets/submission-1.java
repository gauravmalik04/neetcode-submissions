class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        generate(0,nums,new ArrayList<>(),answer);
        return answer;   
    }
    public void generate(int index,int[] arr,List<Integer> curr,List<List<Integer>> subsets){
        subsets.add(new ArrayList<>(curr));
        for(int i=index;i<arr.length;i++){
            curr.add(arr[i]);
            generate(i+1,arr,curr,subsets);
            curr.remove(curr.size()-1);
        }
    }
}
