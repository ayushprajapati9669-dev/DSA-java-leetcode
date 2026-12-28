class Solution {
    static List<List<Integer>> ans=new ArrayList();
    public static void helper(int n,int k,ArrayList<Integer> temp){
        if(k==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        int lastEl=-1;
        if(temp.size()==0){
            lastEl=0;
        }else{
            lastEl=temp.get(temp.size()-1);
        }
        for(int i=lastEl+1;i<=n;i++){
            temp.add(i);
            helper(n,k-1,temp);
            temp.remove(temp.size()-1);
        }
    }
    public static List<List<Integer>> combine(int n, int k) {
        ans.clear();
        helper(n,k,new ArrayList<>());
      return ans;
    }
}