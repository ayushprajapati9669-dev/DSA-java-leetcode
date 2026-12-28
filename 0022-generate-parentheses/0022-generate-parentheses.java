class Solution {
    static List<String> ans=new ArrayList();
    public static void helper(int n,int opening,int closing,String str){
        if(opening==closing && opening==n){
            ans.add(str);
        }
        if(opening<n){
            helper(n,opening+1,closing,str+"(");
        }
        if(closing<opening){
            helper(n,opening,closing+1,str+")");
        }
       
    }
    public static List<String> generateParenthesis(int n) {
        ans.clear();
        helper(n,0,0,"");
        return ans;
    }
}