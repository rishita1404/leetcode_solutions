class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n=image.length;
        int[][] res=new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                int a=image[i][n-j-1];
                res[i][j]=image[i][n-j-1] ^ 1;
            }
        }
        return res;
    }
}