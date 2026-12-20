class Solution {
    public int countBit(int num){
        int count=0;
        while(num>0){
            if(num%2==1){
                count++;
            }
            num=num/2;
        }
        return count;
    }
    public List<String> readBinaryWatch(int turnedOn) {
        ArrayList<String> ans=new ArrayList<>();
        for(int h=0;h<12;h++){
            for(int m=0;m<60;m++){
                int totalLedOn=countBit(h)+countBit(m);
                if(totalLedOn==turnedOn){ // valid time
                  String time=h+":";
                  if(m<10){
                    time+="0";
                  }
                  time+=m;
                  ans.add(time);
                }
            }
        }
        return ans;
    }
}