class Solution {
    String[] numsStr;
    String ans="";
    HashSet<String> s=new HashSet();
    public boolean search(String binaryStr){
       for(int i=0;i<numsStr.length;i++){
         String curr=numsStr[i];
         if(curr.equals(binaryStr)){
            return false;
         }
       }
       return true;
    }
    public void bs(int n,String binaryStr){
        if(n==0){
           if(!s.contains(binaryStr)){
             ans=binaryStr;
           }
           return;
        }
        bs(n-1,binaryStr+"0");
        bs(n-1,binaryStr+"1");
    }
    public String findDifferentBinaryString(String[] nums) {
      numsStr=nums;
      for(int i=0;i<nums.length;i++){
        s.add(nums[i]);
      }
      for(int i=0;i<nums.length;i++){
        s.add(nums[i]);
      }
      bs(nums.length,"");
      return ans;

    }
}