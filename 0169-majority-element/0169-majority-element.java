class Solution {
    public int majorityElement(int[] nums) {
        int x=nums[0];
        int count=0;
        for(int num:nums){
            if(num==x){
                count++;
            }
            else{
                count--;
            }
            if(count<0){
                x=num;
                count=1;
            }
        }
        return x;
    }
}