class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if(k>=nums.length){
            k=nums.length-1;
        }
        HashSet<Integer> set=new HashSet<>();
        for(int i=0; i<=k; i++){
            if(!set.add(nums[i])){
                return true;
            }
        }
        for(int i=k+1; i<nums.length; i++){
            set.remove(nums[i-k-1]);
            if(!set.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}