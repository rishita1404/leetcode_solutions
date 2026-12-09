class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res=new ArrayList<>();
        int i=0;
        while(i<nums.length){
            int a=nums[i];
            while(i+1<nums.length && (long)nums[i]+1==nums[i+1]){
                i++;
            }
            if(a==nums[i]){
                res.add(String.valueOf(a));
            }
            else{
                res.add(a+"->"+nums[i]);
            }
            i++;
        }
        return res;
    }
}