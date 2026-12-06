class Solution {
    public String convertToBase7(int num) {
        int res=0;
        int x=1;
        while(num!=0){
            int d=num%7;
            res=res+d*x;
            x*=10;
            num/=7;
        }
        return String.valueOf(res);
    }
}