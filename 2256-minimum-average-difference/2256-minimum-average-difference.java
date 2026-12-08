class Solution {
    public int minimumAverageDifference(int[] nums) {
        long tsum=0;
        for(int num:nums){
            tsum+=num;
        }
        long sum=0;
        long min=Long.MAX_VALUE;
        int index=-1;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
            tsum-=nums[i];
            long a=sum/(i+1);
            long b=0;
            if(i!=nums.length-1){
                b=tsum/(nums.length-i-1);
            }    
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                index=i;
            }
        }
        return index;
    }
}