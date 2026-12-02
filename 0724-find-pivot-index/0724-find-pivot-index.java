class Solution {
    public int pivotIndex(int[] nums) {
        int tsum=0;
        for(int num:nums){
            tsum+=num;
        }
        int left_sum=0;
        for(int i=0; i<nums.length; i++){
            tsum-=nums[i];
            if(left_sum==tsum){
                return i;
            }
            left_sum+=nums[i];
        }
        return -1;
    }
}