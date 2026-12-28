class Solution {
  static List<List<Integer>> ans=new ArrayList<>();
   public static void helper(int[] candidates,int target,int idx,ArrayList<Integer> subset){
    if(target<0){
      return;
    }
    if(target==0){
        ans.add(new ArrayList<>(subset));
        return;
    }
    for(int i=idx;i<candidates.length;i++){
        if(i>idx && candidates[i]==candidates[i-1]){
            continue;
        }
        subset.add(candidates[i]);
        helper(candidates,target-candidates[i],i+1,subset);
        subset.remove(subset.size()-1);
    }
   }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ans.clear();
        Arrays.sort(candidates);
        helper(candidates,target,0,new ArrayList<>());
        return ans;
    }
}