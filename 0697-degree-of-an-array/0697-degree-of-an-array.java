class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer, Integer> freq=new HashMap<>();
        HashMap<Integer, Integer> first=new HashMap<>();
        HashMap<Integer, Integer> last=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int num=nums[i];
            freq.put(num, freq.getOrDefault(num, 0)+1);
            if(!first.containsKey(num)){
                first.put(num, i);
            }
            last.put(num, i);
        }
        int degree=0;
        int minLen=Integer.MAX_VALUE;
        for(int a:freq.keySet()){
            if(freq.get(a)>degree){
                degree=freq.get(a);
                minLen=last.get(a)-first.get(a)+1;
            }
            else if(freq.get(a)==degree){
                minLen=Math.min(minLen, last.get(a)-first.get(a)+1);
            }
        }
        return minLen;
    }
}