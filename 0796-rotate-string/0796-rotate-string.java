class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()){
            return false;
        }
        String a=goal+goal;
        return a.contains(s);
    }
}