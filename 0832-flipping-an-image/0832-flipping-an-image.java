class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n=image.length;
        int[][] res=new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                int a=image[i][n-j-1];
                if(a==0){
                    res[i][j]=1;
                }
                else{
                    res[i][j]=0;
                }
            }
        }
        return res;
    }
}