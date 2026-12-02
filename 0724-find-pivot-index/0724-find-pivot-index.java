class Solution {
    public int pivotIndex(int[] nums) {
        int tsum=0;
        for(int num:nums){
            tsum+=num;
        }
        int left_sum=0;
        for(int i=0; i<nums.length; i++){
            if(i==0){
                tsum-=nums[i];
            }
            else{
                left_sum+=nums[i-1];
                tsum-=nums[i];
            }
            if(left_sum==tsum){
                return i;
            }
        }
        return -1;
    }
}