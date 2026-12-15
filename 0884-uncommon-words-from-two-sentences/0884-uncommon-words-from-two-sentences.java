class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] c1=s1.split(" ");
        String[] c2=s2.split(" ");
        HashMap<String, Integer> freq1=new HashMap<>();
        HashMap<String, Integer> freq2=new HashMap<>();
        for(String s:c1){
            freq1.put(s, freq1.getOrDefault(s, 0)+1);
        }
        for(String s:c2){
            freq2.put(s, freq2.getOrDefault(s, 0)+1);
        }
        ArrayList<String> res=new ArrayList<>();
        for(String s:freq1.keySet()){
            if(freq1.get(s)==1 && !freq2.containsKey(s)){
                res.add(s);
            }
        }
        for(String s:freq2.keySet()){
            if(freq2.get(s)==1 && !freq1.containsKey(s)){
                res.add(s);
            }
        }
        return res.toArray(new String[0]);
    }
}