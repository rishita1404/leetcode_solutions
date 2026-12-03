class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0){
            return true;
        }
        int i=0;
        int j=0;
        while(i<t.length() && j<s.length()){
            if(s.charAt(j)==t.charAt(i)){
                i++;
                j++;
            }
            else{
                i++;
            }
            if(j==s.length()){
                return true;
            }
        }
        return false;
    }
}