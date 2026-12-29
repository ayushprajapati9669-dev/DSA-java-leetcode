import java.util.*;
class Solution {
    static List<List<Integer>> ans=new ArrayList<>();
    public static void helper(int[] nums,ArrayList<Integer> subset){
        if(subset.size()==nums.length){
            ans.add(new ArrayList<>(subset));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!subset.contains(nums[i])){
               subset.add(nums[i]);
               helper(nums,subset);
               subset.remove(subset.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        ans.clear();
        helper(nums,new ArrayList<>());
        return ans;
    }
}