class Solution {
    public int islands(int c[][],int i,int j){
        if(i<0||j<0||i>=c.length||j>=c[0].length||c[i][j]==0)return 0;
        c[i][j]=0;
        int d=islands(c,i+1,j),
        u=islands(c,i-1,j),
        r=islands(c,i,j+1),
        l=islands(c,i,j-1);
        return 1+d+r+l+u;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int c=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    int n=islands(grid,i,j);
                    c=Math.max(c,n);
                }
            }
        }
        return c;
    }
}