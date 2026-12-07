class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result=new int[2*n];
        int i=0;
        int j=0;
        while(j<2*n){
            result[j++]=nums[i];
            result[j++]=nums[i+n];
            i++;
        }
        return result;
    }
}