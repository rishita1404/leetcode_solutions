class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set=new HashSet<>();
        for(int a:bulbs){
            if(set.contains(a)){
                set.remove(a);
            }
            else{
                set.add(a);
            }
        }
        List<Integer> res=new ArrayList<>();
        for(int a:set){
            res.add(a);
        }
        Collections.sort(res);
        return res;
    }
}