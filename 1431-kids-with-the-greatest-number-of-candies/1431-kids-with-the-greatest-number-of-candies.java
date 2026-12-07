class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> res=new ArrayList<>();
        int maxCandies=0;
        for(int num:candies){
            maxCandies=Math.max(maxCandies, num);
        }
        for(int num:candies){
            if(num+extraCandies >= maxCandies){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }
        return res;
    }
}