class Solution {
    static List<List<Integer>> ans=new ArrayList();
    public static void helper(int[] candidates,int target,ArrayList<Integer> subset,int idx){
        if(target<0){
            return;
        }else if(target==0){
            ans.add(new ArrayList<>(subset));
            return;
        }
      
        for(int i=idx;i<candidates.length;i++){
            subset.add(candidates[i]);
            helper(candidates,target-candidates[i],subset,i);
            subset.remove(subset.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ans.clear();
        helper(candidates,target,new ArrayList<>(),0);
        return ans;
    }
}