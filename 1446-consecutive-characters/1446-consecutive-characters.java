class Solution {
    public int maxPower(String s) {
        if(s.length()==0) return 0;
        int count=1;
        int maxCount=1;
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }
            else{
                maxCount=Math.max(maxCount, count);
                count=1;
            }
        }
        return Math.max(maxCount, count);
    }
}