class Solution {
    public String reverseWords(String s) {
        String[] words=s.split(" ");
        StringBuilder r=new StringBuilder();
        for(int i=0; i<words.length; i++){
            words[i]=reverse(words[i]);
            r.append(words[i]);
            if(i<words.length-1){
                r.append(" ");
            }
        }
        return r.toString();
    }
    public String reverse(String a){
        StringBuilder sb=new StringBuilder(a);
        return sb.reverse().toString();
    }
}