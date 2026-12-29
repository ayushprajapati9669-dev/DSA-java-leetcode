class Solution {
    static List<List<Integer>> ans=new ArrayList();
    public static void helper(int k,int n,ArrayList<Integer> subset,int idx){
        if(n<0) return;
        if(n==0 && subset.size()==k){
            ans.add(new ArrayList<>(subset));
            return;
        }
        for(int i=idx;i<=9;i++){
            subset.add(i);
           helper(k,n-i,subset,i+1);
           subset.remove(subset.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        ans.clear();
        helper(k,n,new ArrayList<>(),1);
        return ans;
    }
}