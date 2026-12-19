class Solution {
    public void islands(char c[][],int i,int j){
        if(i<0||j<0||i>=c.length||j>=c[0].length||c[i][j]=='0')return;
        c[i][j]='0';
        islands(c,i+1,j);
        islands(c,i-1,j);
        islands(c,i,j+1);
        islands(c,i,j-1);
    }
    public int numIslands(char[][] grid) {
        int c=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    c++;
                    islands(grid,i,j);
                }
            }
        }
        return c;
    }
}