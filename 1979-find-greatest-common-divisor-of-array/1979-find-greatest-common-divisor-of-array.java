class Solution {
    public int findGCD(int[] nums) {
        int smallest=Integer.MAX_VALUE;
        int largest=Integer.MIN_VALUE;
        for(int num:nums){
            if(num<smallest){
                smallest=num;
            }
            if(num>largest){
                largest=num;
            }
        }
        return GCD(largest, smallest);
    }
    public int GCD(int i, int j){
        if(j==0){
            return i;
        }
        return GCD(j, i%j);
    }
}