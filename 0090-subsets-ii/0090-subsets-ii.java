class Solution {
    public static List<List<Integer>> ans=new ArrayList<>();
    public static  void ps(int[] nums,int i,List<Integer> subset){
        if(i==nums.length){
           ans.add(new ArrayList<>(subset));
            return;
        }
        // include current element in subset
        subset.add(nums[i]);
        ps(nums,i+1,subset);
        // exclude current element in subset
        subset.remove(subset.size()-1);
        int idx=i+1;
        while(idx<nums.length&& nums[idx]==nums[idx-1]){
            idx++;
        }
        ps(nums,idx,subset);
    }
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        ans.clear();
        Arrays.sort(nums);
        ps(nums,0,new ArrayList());
        return ans;
    }
}