class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map=new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        int count=0;
        boolean hasOdd=false;
        for(char ch:map.keySet()){
            int freq=map.get(ch);
            if(freq%2==0){
                count+=freq;
            }
            else{
                count+=freq-1;
                hasOdd=true;
            }
        }
        if(hasOdd){
            count++;
        }
        return count;
    }
}