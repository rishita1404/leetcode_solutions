class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        ArrayList<int[]> list=new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry:map.entrySet()){
            list.add(new int[]{entry.getKey(), entry.getValue()});
        }
        list.sort((a,b) -> a[1]!=b[1] ? Integer.compare(a[1],b[1]) : Integer.compare(b[0],a[0]));
        int[] res=new int[nums.length];
        int j=0;
        for(int i=0; i<list.size(); i++){
            int n=list.get(i)[1];
            int a=list.get(i)[0];
            while(n>0){
                res[j++]=a;
                n--;
            }
        }
        return res;
    }
}