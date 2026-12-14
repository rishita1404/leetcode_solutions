class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashSet<String> set=new HashSet<>();
        HashMap<String, Integer> map=new HashMap<>();
        for(String b:banned){
            set.add(b);
        }
        StringBuilder p=new StringBuilder();
        for(char ch: paragraph.toCharArray()){
            if(Character.isLetter(ch)){
                p.append(Character.toLowerCase(ch));
            }
            else{
                String r=p.toString();
                if(!set.contains(r) && r.length()!=0){
                    map.put(r, map.getOrDefault(r, 0)+1);
                }
                p.setLength(0);
            }
        }
        String r=p.toString();
        if(!set.contains(r) && r.length()!=0){
            map.put(r, map.getOrDefault(r, 0)+1);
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