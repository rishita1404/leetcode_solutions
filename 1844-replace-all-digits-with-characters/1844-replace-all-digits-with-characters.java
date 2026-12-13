class Solution {
    public String replaceDigits(String s) {
        StringBuilder res=new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(i%2==0){
                res.append(s.charAt(i));
            }
            else{
                int a=s.charAt(i)-'0';
                char b=s.charAt(i-1);
                char c=(char)(b+a);
                res.append(c);
            }
        }
        return res.toString();
    }
}