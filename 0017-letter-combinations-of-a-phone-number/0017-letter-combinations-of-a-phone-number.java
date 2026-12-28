class Solution {
    static List<String> ans=new ArrayList();
    static HashMap<Character,String> hm=new HashMap();
    public static void helper(String digits,int idx,String str){
     if(idx==digits.length()){
       ans.add(str);
       return;
     }
     String s=hm.get(digits.charAt(idx));
     for(int i=0;i<s.length();i++){
        helper(digits,idx+1,str+s.charAt(i));
     }
    }
    public static List<String> letterCombinations(String digits) {
    ans.clear();
       hm.put('2',"abc");
       hm.put('3',"def");
       hm.put('4',"ghi");
       hm.put('5',"jkl");
       hm.put('6',"mno");
       hm.put('7',"pqrs");
       hm.put('8',"tuv");
       hm.put('9',"wxyz");
        helper(digits,0,"");
        return ans;
    }
}