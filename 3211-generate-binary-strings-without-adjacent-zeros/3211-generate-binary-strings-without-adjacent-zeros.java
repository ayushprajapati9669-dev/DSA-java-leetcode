class Solution {
    ArrayList<String> ans=new ArrayList();
    public void gbs(int n,String bs){
        if(n==0){
            ans.add(bs);
            return ;
        }
        if(bs.equals("")||bs.charAt(bs.length()-1)!='0'){
            gbs(n-1,bs+"0");
        }
        gbs(n-1,bs+"1");
    }
    public List<String> validStrings(int n) {
        ans.clear();
        gbs(n,"");
        return ans;
    }
}