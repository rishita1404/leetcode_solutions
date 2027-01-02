class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                int a=ch-'0';
                set.add(a);
            }
        }
        int largest=-1;
        int second=-1;
        for(int a:set){
            if(a>largest){
                second=largest;
                largest=a;
            }
            else if(a>second && a<largest){
                second=a;
            }
        }
        return second;
    }
}