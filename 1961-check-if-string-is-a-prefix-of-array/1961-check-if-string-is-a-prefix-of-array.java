class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder a=new StringBuilder();
        for(int i=0; i<words.length; i++){
            a.append(words[i]);
            if(a.length()>s.length()) return false;
            if(a.toString().equals(s)) return true;
        }
        return false;
    }
}