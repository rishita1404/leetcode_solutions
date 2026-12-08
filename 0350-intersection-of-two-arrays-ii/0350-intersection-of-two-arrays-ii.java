class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> freq=new HashMap<>();
        for(int i=0; i<nums1.length; i++){
            freq.put(nums1[i], freq.getOrDefault(nums1[i], 0)+1);
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0; i<nums2.length; i++){
            if(freq.containsKey(nums2[i]) && freq.get(nums2[i])>0){
                res.add(nums2[i]);
                freq.put(nums2[i], freq.get(nums2[i])-1);
            }
        }
        int[] ans=new int[res.size()];
        for(int i=0; i<res.size(); i++){
            ans[i]=res.get(i);
        }
        return ans;
    }
}