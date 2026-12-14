class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums);
        generate(0,nums,new ArrayList<>(),answer);
        return answer;
    }
    public void generate(int start,int[] arr,List<Integer> current,List<List<Integer>> subsets){
        subsets.add(new ArrayList<>(current));
        for(int i=start;i<arr.length;i++){
            if(i>start && arr[i]==arr[i-1]) continue;
            current.add(arr[i]);
            generate(i+1,arr,current,subsets);
            current.remove(current.size()-1);
        }
    }
}
