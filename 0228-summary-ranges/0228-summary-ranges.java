class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res=new ArrayList<>();
        int i=0;
        while(i<nums.length){
            int a=nums[i];
            int b=nums[i];
            while(i+1<nums.length && (long)b+1==nums[i+1]){
                b=nums[i+1];
                i++;
            }
            if(a==b){
                res.add(String.valueOf(a));
            }
            else{
                res.add(a+"->"+b);
            }
            i++;
        }
        return res;
    }
}