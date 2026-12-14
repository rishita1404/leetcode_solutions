class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String, Integer> map=new HashMap<>();
        for(int i=0; i<list1.length; i++){
            map.put(list1[i], i);
        }
        List<String> res=new ArrayList<>();
        int minsum=Integer.MAX_VALUE;
        for(int i=0; i<list2.length; i++){
            String s=list2[i];
            if(map.containsKey(s)){
                int sum=i+map.get(s);
                if(sum<minsum){
                    minsum=sum;
                    res.clear();
                    res.add(s);
                }
                else if(sum==minsum){
                    res.add(s);
                }
            }
        }
        return res.toArray(new String[0]);
    }
}