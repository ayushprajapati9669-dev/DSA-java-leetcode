class Solution {
    public static List<List<Integer>> ans=new ArrayList<>();
    public static HashMap<String,Boolean> hm=new HashMap();
    public static  void ps(int[] nums,int i,List<Integer> subset){
        if(i==nums.length){
            String key="#";
            for(int j=0;j<subset.size();j++){
                key+=String.valueOf(subset.get(j))+",";
            }
            if(!hm.containsKey(key)){
                hm.put(key,true);
                ans.add(new ArrayList(subset));
            }
            return;
        }
        // include current element in subset
        subset.add(nums[i]);
        ps(nums,i+1,subset);
        // exclude current element in subset
        subset.remove(subset.size()-1);
        ps(nums,i+1,subset);
    }
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        ans.clear();
        hm.clear();
        Arrays.sort(nums);
        ps(nums,0,new ArrayList());
        return ans;
    }
}