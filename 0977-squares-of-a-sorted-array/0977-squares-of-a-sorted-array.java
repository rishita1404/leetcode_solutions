class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];
        int left=0;
        int right=n-1;
        int k=n-1;
        while(left<=right){
            int lsq=nums[left]*nums[left];
            int rsq=nums[right]*nums[right];
            if(lsq>rsq){
                result[k--]=lsq;
                left++;
            }
            else{
                result[k--]=rsq;
                right--;
            }
        }
        return result;
    }
}