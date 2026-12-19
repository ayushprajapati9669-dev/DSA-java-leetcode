import java.util.*;
class Solution {
    static List<List<Integer>> ans=new ArrayList();
    public static void ps(int[] nums,int idx,List<Integer> li){
        if(nums.length==idx){
         ans.add(new ArrayList(li));
         return; 
        }
        li.add(nums[idx]);
        ps(nums,idx+1,li);
        li.remove(li.size()-1);
        ps(nums,idx+1,li);
    }
    public static List<List<Integer>> subsets(int[] nums) {
        ans.clear();
         ps(nums,0,new ArrayList<>());
         return ans;
    }
}