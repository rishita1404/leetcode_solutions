class Solution {
    public boolean halvesAreAlike(String s) {
        int n=s.length()/2;
        int count1=0;
        int count2=0;
        for(int i=0; i<n; i++){
            char c1=Character.toLowerCase(s.charAt(i));
            if(c1=='a' || c1=='e' || c1=='i' || c1=='o' || c1=='u'){
                count1++;
            }
            char c2=Character.toLowerCase(s.charAt(n+i));
            if(c2=='a' || c2=='e' || c2=='i' || c2=='o' || c2=='u'){
                count2++;
            }
        }
        if(count1==count2) return true;
        return false;
    }
}