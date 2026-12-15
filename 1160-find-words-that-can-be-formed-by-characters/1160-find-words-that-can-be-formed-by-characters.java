class Solution {
    public int countCharacters(String[] words, String chars) {
        // HashMap<Character, Integer> freq=new HashMap<>();
        int[] freq=new int[26];
        for(char ch:chars.toCharArray()){
            // freq.put(ch, freq.getOrDefault(ch, 0)+1);
            freq[ch-'a']++;
        }
        int count=0;
        for(String word:words){
            // HashMap<Character, Integer> temp=new HashMap<>();
            int[] temp=new int[26];
            boolean valid=true;
            for(char ch:word.toCharArray()){
                // temp.put(ch, temp.getOrDefault(ch, 0)+1);
                temp[ch-'a']++;
                // if(temp.get(ch)>freq.getOrDefault(ch, 0)){
                if(temp[ch-'a']>freq[ch-'a']){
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