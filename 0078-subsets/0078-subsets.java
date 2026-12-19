import java.util.*;
class Solution {
    static List<List<Integer>> ans=new ArrayList();
    public static void ps(int[] nums,int idx,List<Integer> subset){
        if(nums.length==idx){
         ans.add(new ArrayList(subset));
         return; 
        }
        subset.add(nums[idx]);
        ps(nums,idx+1,subset);
        subset.remove(subset.size()-1);
        ps(nums,idx+1,subset);
    }
    public static List<List<Integer>> subsets(int[] nums) {
        ans.clear();
         ps(nums,0,new ArrayList<>());
         return ans;
    }
}