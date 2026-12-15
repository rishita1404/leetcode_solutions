class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashSet<String> set=new HashSet<>();
        HashMap<String, Integer> map=new HashMap<>();
        for(String b:banned){
            set.add(b);
        }
        String[] para=paragraph.toLowerCase().split("[^a-z]+");
        for(String p:para){
            if(!set.contains(p)){
                map.put(p, map.getOrDefault(p, 0)+1);
            }
        }
        String res=new String();
        int count=0;
        for(String a:map.keySet()){
            if(map.get(a)>count){
                count=map.get(a);
                res=a;
            }
        }
        return res;
    }
}