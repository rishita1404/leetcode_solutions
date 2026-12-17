class Solution {
    public String findDifferentBinaryString(String[] nums) {
        HashSet<String> num=new HashSet<>();
        for(String s:nums){
            num.add(s);
        }
        ArrayList<String> strings=new ArrayList<>();
        int n=nums[0].length();
        generateStrings("", n, strings);
        for(String s:strings){
            if(!num.contains(s)){
                return s;
            }
        }
        return "";
    }
    public void generateStrings(String a, int n, ArrayList<String> strings){
        if(a.length()==n){
            strings.add(a);
            return;
        }
        generateStrings(a+"0", n, strings);
        generateStrings(a+"1", n, strings);
    }
}