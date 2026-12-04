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
        while(largest%smallest!=0){
            int rem=largest%smallest;
            largest=smallest;
            smallest=rem;
        }
        return smallest;
    }
}