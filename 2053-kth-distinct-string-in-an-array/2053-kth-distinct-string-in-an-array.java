class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> freq=new HashMap<>();
        for(String s:arr){
            freq.put(s, freq.getOrDefault(s, 0)+1);
        }
        int i=0;
        for(String s:arr){
            if(freq.get(s)==1){
                i++;
            }
            if(i==k){
                return s;
            }
        }
        return "";
    }
}