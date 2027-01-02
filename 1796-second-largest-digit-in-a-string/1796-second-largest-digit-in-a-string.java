class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                int a=ch-'0';
                if(a>largest){
                    second=largest;
                    largest=a;
                }
                else if(a>second && a<largest){
                    second=a;
                }
            }
        }
        return second;
    }
}