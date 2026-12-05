class Solution {
    public String resultingString(String s) {
        StringBuilder res=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(res.length()>0){
                char top=res.charAt(res.length()-1);
                int diff=Math.abs(ch-top);
                if(diff==1 || diff==25){
                    res.deleteCharAt(res.length()-1);
                    continue;
                }
            }
            res.append(ch);
        }
        return res.toString();
    }
}