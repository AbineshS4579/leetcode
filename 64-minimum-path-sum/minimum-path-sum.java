class Solution {
public int minPathSum(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int tem[][]=new int[n][m];
        tem[0][0]=grid[0][0];
        for(int i=1;i<m;i++){
            tem[0][i]=tem[0][i-1]+grid[0][i];
        }
        for(int i=1;i<n;i++){
            tem[i][0]=tem[i-1][0]+grid[i][0];
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                tem[i][j]=grid[i][j]+Math.min(tem[i-1][j],tem[i][j-1]);
            }
        }
        return tem[n-1][m-1];
    }
}