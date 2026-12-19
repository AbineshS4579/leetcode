class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int a[][]=new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++){
        int h=image[0].length;
            for(int j=0;j<image[0].length;j++){
                if(image[i][j]==1){
                    a[i][--h]=0;
                }
                else
                a[i][--h]=1;
            }
        }
        return a;
    }
}