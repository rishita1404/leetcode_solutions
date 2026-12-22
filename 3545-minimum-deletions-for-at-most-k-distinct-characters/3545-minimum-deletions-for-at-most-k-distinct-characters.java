class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        ArrayList<int[]> arr=new ArrayList<>();
        for(Map.Entry<Character, Integer> entry: map.entrySet()){
            arr.add(new int[]{entry.getKey(), entry.getValue()});
        }
        arr.sort((a,b) -> Integer.compare(a[1], b[1]));
        int count=0;
        int n=arr.size();
        for(int i=0; i<n-k; i++){
            count+=arr.get(i)[1];
        }
        return count;
    }
}