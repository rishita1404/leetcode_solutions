class Solution {
    public int countCharacters(String[] words, String chars) {
        HashMap<Character, Integer> freq=new HashMap<>();
        for(char ch:chars.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0)+1);
        }
        int count=0;
        for(String word:words){
            HashMap<Character, Integer> temp=new HashMap<>();
            boolean valid=true;
            for(char ch:word.toCharArray()){
                temp.put(ch, temp.getOrDefault(ch, 0)+1);
                if(temp.get(ch)>freq.getOrDefault(ch, 0)){
                    valid=false;
                    break;
                }
            }
            if(valid){
                count+=word.length();
            }
        }
        return count;
    }
}