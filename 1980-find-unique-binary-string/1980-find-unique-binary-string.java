class Solution {
    String[] numsStr;
    String ans="";

    public boolean search(String binaryStr){
       for(int i=0;i<numsStr.length;i++){
         String curr=numsStr[i];
         if(curr.equals(binaryStr)){
            return false;
         }
       }
       return true;
    }
    public boolean bs(int n,String binaryStr){
        if(n==0){
           if(search(binaryStr)){
                  ans=binaryStr;
                  return true;
           }; 
           return false;
           
        }
       return  bs(n-1,binaryStr+"0") || bs(n-1,binaryStr+"1");
        
    }
    public String findDifferentBinaryString(String[] nums) {
      numsStr=nums;
      bs(nums.length,"");
      return ans;

    }
}