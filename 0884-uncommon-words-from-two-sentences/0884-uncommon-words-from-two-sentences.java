class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] c1=s1.split(" ");
        String[] c2=s2.split(" ");
        HashMap<String, Integer> freq=new HashMap<>();
        for(String s:c1){
            freq.put(s, freq.getOrDefault(s, 0)+1);
        }
        for(String s:c2){
            freq.put(s, freq.getOrDefault(s, 0)+1);
        }
        ArrayList<String> res=new ArrayList<>();
        for(String s:freq.keySet()){
            if(freq.get(s)==1){
                res.add(s);
            }
        }
        return res.toArray(new String[0]);
    }
}